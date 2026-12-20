package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.*;

import com.ocmms.cmms.OcmmsApp;
import com.ocmms.cmms.config.AsyncSyncConfiguration;
import com.ocmms.cmms.config.JacksonHibernateConfiguration;
import com.ocmms.cmms.service.MaterialStockService.Document;
import com.ocmms.cmms.service.MaterialStockService.Line;
import com.ocmms.cmms.service.MaterialStockService.Location;
import com.ocmms.cmms.service.MaterialStockService.ReconciliationRequest;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;
import org.testcontainers.containers.MySQLContainer;

@SpringBootTest(
    classes = {
        OcmmsApp.class,
        AsyncSyncConfiguration.class,
        JacksonHibernateConfiguration.class,
        MaterialStockServiceIT.DatabaseConfiguration.class,
    }
)
@ActiveProfiles("testdev")
@TestPropertySource(
    properties = {
        "spring.datasource.hikari.maximum-pool-size=8",
        "spring.datasource.hikari.auto-commit=true",
        "spring.jpa.properties.hibernate.connection.provider_disables_autocommit=false",
    }
)
class MaterialStockServiceIT {

    @TestConfiguration(proxyBeanMethods = false)
    static class DatabaseConfiguration {

        @Bean
        @ServiceConnection
        MySQLContainer<?> database() {
            return new MySQLContainer<>("mysql:8.4");
        }
    }

    @Autowired
    MaterialStockService service;

    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    MaterialInventoryService materialService;

    @Autowired
    ProcurementInformationService procurementService;

    @Autowired
    PlatformTransactionManager transactionManager;

    long material;
    long location;
    long procurement;

    @BeforeEach
    void setup() {
        String key = UUID.randomUUID().toString();
        jdbc.update(
            "insert into warehouse(code,created_by,created_date,last_modified_by,last_modified_date) values (?,'test',now(),'test',now())",
            key
        );
        long warehouse = jdbc.queryForObject("select id from warehouse where code=?", Long.class, key);
        jdbc.update(
            "insert into material_inventory(code,available_stock,created_by,created_date,last_modified_by,last_modified_date) values (?,10,'test',now(),'test',now())",
            key
        );
        material = jdbc.queryForObject("select id from material_inventory where code=?", Long.class, key);
        location = service.saveLocation(null, new Location(null, key, null, warehouse)).id();
        jdbc.update(
            "insert into procurement_information(requisition,quantity,instocked,material_inventory_id,created_by,created_date,last_modified_by,last_modified_date) values (?,5,0,?,'test',now(),'test',now())",
            key,
            material
        );
        procurement = jdbc.queryForObject("select id from procurement_information where requisition=?", Long.class, key);
    }

    private Document draft(String kind, String quantity, Long procurementId) {
        return service.saveDocument(
            null,
            new Document(null, kind, null, List.of(new Line(material, location, new BigDecimal(quantity), procurementId, null, null)))
        );
    }

    @Test
    void countDetectsChangeAndReturnAndReverseOnlyOnce() {
        service.transition(draft("OPENING", "10", null).id(), false);
        Document count = draft("COUNT", "10", null);
        Document issue = service.transition(draft("ISSUE", "2", null).id(), false);
        service.transition(issue.id(), true);
        assertThatThrownBy(() -> service.transition(count.id(), false)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> service.transition(issue.id(), true)).isInstanceOf(ResponseStatusException.class);
        assertThat(service.balances())
            .filteredOn(b -> b.materialId().equals(material) && b.locationId().equals(location))
            .singleElement()
            .satisfies(b -> assertThat(b.quantity()).isEqualByComparingTo("10"));
    }

    @Test
    void concurrentIssuesCannotOverdraw() throws Exception {
        service.transition(draft("OPENING", "10", null).id(), false);
        long a = draft("ISSUE", "7", null).id();
        long b = draft("ISSUE", "7", null).id();
        CountDownLatch start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var one = pool.submit(() -> attempt(start, a));
            var two = pool.submit(() -> attempt(start, b));
            start.countDown();
            assertThat(List.of(one.get(30, TimeUnit.SECONDS), two.get(30, TimeUnit.SECONDS))).containsExactlyInAnyOrder(true, false);
        }
        assertThat(
            jdbc.queryForObject(
                "select quantity from material_stock_balance where material_id=? and location_id=?",
                BigDecimal.class,
                material,
                location
            )
        ).isEqualByComparingTo("3");
    }

    @Test
    void concurrentReceiptsCannotExceedProcurementAndCreateOneBalance() throws Exception {
        long a = draft("RECEIPT", "4", procurement).id();
        long b = draft("RECEIPT", "4", procurement).id();
        CountDownLatch start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var one = pool.submit(() -> attempt(start, a));
            var two = pool.submit(() -> attempt(start, b));
            start.countDown();
            assertThat(List.of(one.get(30, TimeUnit.SECONDS), two.get(30, TimeUnit.SECONDS))).containsExactlyInAnyOrder(true, false);
        }
        assertThat(
            jdbc.queryForObject("select instocked from procurement_information where id=?", BigDecimal.class, procurement)
        ).isEqualByComparingTo("4");
        assertThat(
            jdbc.queryForObject(
                "select count(*) from material_stock_balance where material_id=? and location_id=?",
                Long.class,
                material,
                location
            )
        ).isEqualTo(1);
    }

    @Test
    void procurementUpdateAndReceiptShareLock() throws Exception {
        long receipt = draft("RECEIPT", "4", procurement).id();
        var update = procurementService.findOne(procurement).orElseThrow();
        update.setQuantity(new BigDecimal("3"));
        CountDownLatch start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var one = pool.submit(() -> attempt(start, receipt));
            var two = pool.submit(() -> {
                start.await();
                try {
                    procurementService.update(update);
                    return true;
                } catch (ResponseStatusException ex) {
                    return false;
                }
            });
            start.countDown();
            assertThat(List.of(one.get(30, TimeUnit.SECONDS), two.get(30, TimeUnit.SECONDS))).containsExactlyInAnyOrder(true, false);
        }
    }

    @Test
    void rejectsDuplicateLinesAndExcessOpening() {
        Line line = new Line(material, location, BigDecimal.ONE, null, null, null);
        assertThatThrownBy(() -> service.saveDocument(null, new Document(null, "ISSUE", null, List.of(line, line)))).isInstanceOf(
            ResponseStatusException.class
        );
        assertThatThrownBy(() -> service.transition(draft("OPENING", "11", null).id(), false)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void rejectsMismatchedAndUnknownProcurement() {
        jdbc.update("update procurement_information set material_inventory_id=null where id=?", procurement);
        assertThatThrownBy(() -> draft("RECEIPT", "1", procurement)).isInstanceOf(ResponseStatusException.class);
        jdbc.update("update procurement_information set material_inventory_id=?,instocked=null where id=?", material, procurement);
        long receipt = draft("RECEIPT", "1", procurement).id();
        assertThatThrownBy(() -> service.transition(receipt, false)).isInstanceOf(ResponseStatusException.class);
    }

    private boolean attempt(CountDownLatch start, long id) throws InterruptedException {
        start.await();
        try {
            service.transition(id, false);
            return true;
        } catch (ResponseStatusException ex) {
            return false;
        }
    }

    @Test
    void guardsQuantityAndUnknownValues() {
        var m = materialService.findOne(material).orElseThrow();
        m.setAvailableStock(new BigDecimal("11"));
        assertThatThrownBy(() -> materialService.update(m)).isInstanceOf(ResponseStatusException.class);
        var p = procurementService.findOne(procurement).orElseThrow();
        p.setInstocked(new BigDecimal("1"));
        assertThatThrownBy(() -> procurementService.update(p)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> draft("RECEIPT", "0.001", null)).isInstanceOf(ResponseStatusException.class);
        jdbc.update("update material_inventory set available_stock=null where id=?", material);
        assertThatThrownBy(() -> service.transition(draft("RECEIPT", "1", null).id(), false)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @WithMockUser(username = "auditor")
    void realDatabasePreservesOmittedValuesAndRecordsReconciliation() {
        var m = materialService.findOne(material).orElseThrow();
        m.setAvailableStock(null);
        materialService.update(m);
        assertThat(materialService.findOne(material).orElseThrow().getAvailableStock()).isEqualByComparingTo("10");
        var p = procurementService.findOne(procurement).orElseThrow();
        p.setInstocked(null);
        procurementService.update(p);
        assertThat(procurementService.findOne(procurement).orElseThrow().getInstocked()).isEqualByComparingTo("0");
        jdbc.update("update material_inventory set available_stock=null where id=?", material);
        var audit = service.reconcileMaterial(material, new ReconciliationRequest(new BigDecimal("8.50")));
        assertThat(audit.reconciledBy()).isEqualTo("auditor");
        assertThat(
            jdbc.queryForObject("select quantity from material_stock_reconciliation where id=?", BigDecimal.class, audit.id())
        ).isEqualByComparingTo("8.50");
        assertThatThrownBy(() -> service.reconcileMaterial(material, new ReconciliationRequest(BigDecimal.ONE))).isInstanceOf(
            ResponseStatusException.class
        );
    }

    @Test
    void realDatabaseCountUpdateCannotRefreshSnapshot() {
        service.transition(draft("OPENING", "10", null).id(), false);
        Document count = draft("COUNT", "10", null);
        service.transition(draft("ISSUE", "2", null).id(), false);
        Document updated = service.saveDocument(
            count.id(),
            new Document(null, "COUNT", null, List.of(new Line(material, location, new BigDecimal("8"), null, null, null)))
        );
        assertThat(updated.lines().get(0).snapshotQuantity()).isEqualByComparingTo("10");
        assertThat(updated.lines().get(0).snapshotRevision()).isEqualTo(count.lines().get(0).snapshotRevision());
        assertThatThrownBy(() -> service.transition(count.id(), false)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void realDatabaseStoresReversalAsImmutableDocument() {
        Document posted = service.transition(draft("RECEIPT", "3", procurement).id(), false);
        Document reversal = service.transition(posted.id(), true);
        assertThat(reversal.originalDocumentId()).isEqualTo(posted.id());
        assertThat(reversal.lines().get(0).postedDelta()).isEqualByComparingTo("-3");
        assertThat(service.documents())
            .filteredOn(d -> d.id().equals(posted.id()))
            .singleElement()
            .satisfies(d -> assertThat(d.status()).isEqualTo("REVERSED"));
        assertThatThrownBy(() -> service.transition(posted.id(), true)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> service.transition(reversal.id(), true)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void procurementUpdateUsesCurrentReadEvenWhenTransactionHasOldSnapshot() throws Exception {
        String key = UUID.randomUUID().toString();
        jdbc.update(
            "insert into material_inventory(code,available_stock,created_by,created_date,last_modified_by,last_modified_date) values (?,0,'test',now(),'test',now())",
            key
        );
        long otherId = jdbc.queryForObject("select id from material_inventory where code=?", Long.class, key);
        var update = procurementService.findOne(procurement).orElseThrow();
        MaterialInventoryDTO other = new MaterialInventoryDTO();
        other.setId(otherId);
        update.setMaterialInventory(other);
        CountDownLatch snapshotTaken = new CountDownLatch(1);
        CountDownLatch draftCreated = new CountDownLatch(1);
        try (var pool = Executors.newSingleThreadExecutor()) {
            var result = pool.submit(() -> {
                TransactionTemplate transaction = new TransactionTemplate(transactionManager);
                transaction.setIsolationLevel(TransactionDefinition.ISOLATION_REPEATABLE_READ);
                return transaction.execute(s -> {
                    jdbc.queryForObject("select count(*) from material_stock_line", Long.class);
                    snapshotTaken.countDown();
                    try {
                        if (!draftCreated.await(10, TimeUnit.SECONDS)) throw new IllegalStateException("timeout");
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException(ex);
                    }
                    return procurementService.update(update);
                });
            });
            assertThat(snapshotTaken.await(10, TimeUnit.SECONDS)).isTrue();
            draft("RECEIPT", "1", procurement);
            draftCreated.countDown();
            assertThatThrownBy(() -> result.get(10, TimeUnit.SECONDS)).hasCauseInstanceOf(ResponseStatusException.class);
        }
    }
}

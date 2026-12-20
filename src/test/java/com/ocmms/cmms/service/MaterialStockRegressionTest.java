package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.service.MaterialStockService.*;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.sql.DataSource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;

class MaterialStockRegressionTest {

    private JdbcTemplate jdbc;
    private TransactionTemplate tx;
    private MaterialStockService service;
    private StockCrudGuard guard;
    private MaterialInventory material;
    private ProcurementInformation procurement;
    private long location;
    private long otherLocation;

    @BeforeEach
    void setup() {
        DataSource ds = new DriverManagerDataSource("jdbc:h2:mem:" + UUID.randomUUID() + ";MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", "");
        jdbc = new JdbcTemplate(ds);
        tx = new TransactionTemplate(new DataSourceTransactionManager(ds));
        jdbc.execute("create table warehouse(id bigint primary key)");
        jdbc.execute(
            "create table stock_location(id bigint auto_increment primary key,code varchar(255) unique,description varchar(255),warehouse_id bigint not null)"
        );
        jdbc.execute(
            "create table material_stock_document(id bigint auto_increment primary key,kind varchar(16) not null,status varchar(16) not null,original_document_id bigint unique)"
        );
        jdbc.execute(
            "create table material_stock_balance(id bigint auto_increment primary key,material_id bigint not null,location_id bigint not null,quantity decimal(21,2) not null,revision bigint not null,unique(material_id,location_id))"
        );
        jdbc.execute(
            "create table material_stock_line(id bigint auto_increment primary key,document_id bigint not null,material_id bigint not null,location_id bigint not null,quantity decimal(21,2) not null,procurement_id bigint,snapshot_quantity decimal(21,2),snapshot_revision bigint,posted_delta decimal(21,2),unique(document_id,material_id,location_id))"
        );
        jdbc.execute(
            "create table material_stock_count_snapshot(document_id bigint not null,material_id bigint not null,location_id bigint not null,snapshot_quantity decimal(21,2) not null,snapshot_revision bigint not null,primary key(document_id,material_id,location_id))"
        );
        jdbc.execute(
            "create table material_stock_reconciliation(id bigint auto_increment primary key,entity_type varchar(16) not null,entity_id bigint not null,previous_value_known boolean not null,previous_quantity decimal(21,2),quantity decimal(21,2) not null,reconciled_by varchar(255) not null,reconciled_at timestamp not null,unique(entity_type,entity_id))"
        );
        jdbc.update("insert into warehouse values (1),(2)");
        EntityManager em = mock(EntityManager.class);
        material = new MaterialInventory().id(1L).availableStock(new BigDecimal("10"));
        procurement = new ProcurementInformation().id(2L).quantity(new BigDecimal("5")).instocked(BigDecimal.ZERO);
        procurement.setMaterialInventory(material);
        when(em.find(eq(MaterialInventory.class), eq(1L), any(LockModeType.class))).thenReturn(material);
        when(em.find(eq(MaterialInventory.class), eq(1L))).thenReturn(material);
        when(em.find(eq(ProcurementInformation.class), eq(2L), any(LockModeType.class))).thenReturn(procurement);
        when(em.find(eq(ProcurementInformation.class), eq(2L))).thenReturn(procurement);
        service = new MaterialStockService(jdbc, em);
        guard = new StockCrudGuard(em, jdbc);
        location = tx.execute(s -> service.saveLocation(null, new Location(null, "A", null, 1L)).id());
        otherLocation = tx.execute(s -> service.saveLocation(null, new Location(null, "B", null, 1L)).id());
        SecurityContextHolder.getContext().setAuthentication(new TestingAuthenticationToken("auditor", "unused", "ROLE_USER"));
    }

    @AfterEach
    void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }

    private Line line(long loc, String quantity, Long proc) {
        return new Line(1L, loc, new BigDecimal(quantity), proc, null, null);
    }

    private Document draft(String kind, Line... lines) {
        return tx.execute(s -> service.saveDocument(null, new Document(null, kind, null, List.of(lines))));
    }

    private Document post(Document doc) {
        return tx.execute(s -> service.transition(doc.id(), false));
    }

    private Document reverse(Document doc) {
        return tx.execute(s -> service.transition(doc.id(), true));
    }

    @Test
    void countUpdatePreservesSnapshotEvenAfterRemovalAndReaddition() {
        post(draft("OPENING", line(location, "5", null)));
        Document count = draft("COUNT", line(location, "5", null));
        long revision = count.lines().get(0).snapshotRevision();
        post(draft("RECEIPT", line(location, "2", null)));
        Document updated = tx.execute(s ->
            service.saveDocument(
                count.id(),
                new Document(null, "COUNT", null, List.of(line(location, "6", null), line(otherLocation, "0", null)))
            )
        );
        assertThat(updated.lines().get(0).snapshotQuantity()).isEqualByComparingTo("5");
        assertThat(updated.lines().get(0).snapshotRevision()).isEqualTo(revision);
        assertThat(updated.lines().get(1).snapshotRevision()).isZero();
        tx.execute(s -> service.saveDocument(count.id(), new Document(null, "COUNT", null, List.of(line(otherLocation, "0", null)))));
        Document readded = tx.execute(s ->
            service.saveDocument(
                count.id(),
                new Document(null, "COUNT", null, List.of(line(location, "7", null), line(otherLocation, "0", null)))
            )
        );
        assertThat(readded.lines().get(0).snapshotRevision()).isEqualTo(revision);
        assertThatThrownBy(() -> post(readded)).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void zeroCountAdjustmentDoesNotInvalidateAnotherCount() {
        Document first = draft("COUNT", line(location, "0", null));
        Document second = draft("COUNT", line(location, "0", null));
        assertThat(post(first).lines().get(0).postedDelta()).isEqualByComparingTo("0");
        assertThat(post(second).status()).isEqualTo("POSTED");
        assertThat(jdbc.queryForObject("select count(*) from material_stock_balance", Long.class)).isZero();
    }

    @Test
    void countReversalRecordsOppositeOfActualAdjustment() {
        post(draft("OPENING", line(location, "10", null)));
        Document counted = post(draft("COUNT", line(location, "7", null)));
        assertThat(counted.lines().get(0).postedDelta()).isEqualByComparingTo("-3");
        Document reversal = reverse(counted);
        assertThat(reversal.lines().get(0).postedDelta()).isEqualByComparingTo("3");
        assertThat(
            jdbc.queryForObject("select quantity from material_stock_balance where location_id=?", BigDecimal.class, location)
        ).isEqualByComparingTo("10");
    }

    @Test
    void reversalIsSeparateImmutableAndExposesActualDeltas() {
        Document original = post(draft("RECEIPT", line(location, "3", 2L)));
        assertThat(original.lines().get(0).postedDelta()).isEqualByComparingTo("3");
        Document reversal = reverse(original);
        assertThat(reversal.id()).isNotEqualTo(original.id());
        assertThat(reversal.originalDocumentId()).isEqualTo(original.id());
        assertThat(reversal.lines().get(0).postedDelta()).isEqualByComparingTo("-3");
        assertThat(service.documents())
            .filteredOn(d -> d.id().equals(original.id()))
            .singleElement()
            .satisfies(d -> assertThat(d.status()).isEqualTo("REVERSED"));
        assertThat(service.documents())
            .filteredOn(d -> d.id().equals(reversal.id()))
            .singleElement()
            .satisfies(d -> assertThat(d.originalDocumentId()).isEqualTo(original.id()));
        assertThat(material.getAvailableStock()).isEqualByComparingTo("10");
        assertThat(procurement.getInstocked()).isEqualByComparingTo("0");
        assertThatThrownBy(() -> reverse(original)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> reverse(reversal)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> tx.execute(s -> service.saveDocument(reversal.id(), reversal))).isInstanceOf(
            ResponseStatusException.class
        );
        assertThatThrownBy(() -> tx.executeWithoutResult(s -> service.deleteDocument(reversal.id()))).isInstanceOf(
            ResponseStatusException.class
        );
    }

    @Test
    void failedReversalRollsBackItsDocument() {
        Document receipt = post(draft("RECEIPT", line(location, "3", 2L)));
        post(draft("ISSUE", line(location, "2", null)));
        assertThatThrownBy(() -> reverse(receipt)).isInstanceOf(ResponseStatusException.class);
        assertThat(
            jdbc.queryForObject("select count(*) from material_stock_document where original_document_id=?", Long.class, receipt.id())
        ).isZero();
        assertThat(jdbc.queryForObject("select status from material_stock_document where id=?", String.class, receipt.id())).isEqualTo(
            "POSTED"
        );
    }

    @Test
    void simultaneousReversalsCreateOnlyOneDocument() throws Exception {
        Document receipt = post(draft("RECEIPT", line(location, "3", 2L)));
        CountDownLatch start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var one = pool.submit(() -> tryReverse(start, receipt));
            var two = pool.submit(() -> tryReverse(start, receipt));
            start.countDown();
            assertThat(List.of(one.get(10, TimeUnit.SECONDS), two.get(10, TimeUnit.SECONDS))).containsExactlyInAnyOrder(true, false);
        }
        assertThat(
            jdbc.queryForObject("select count(*) from material_stock_document where original_document_id=?", Long.class, receipt.id())
        ).isEqualTo(1);
    }

    private boolean tryReverse(CountDownLatch start, Document doc) throws InterruptedException {
        start.await();
        try {
            reverse(doc);
            return true;
        } catch (ResponseStatusException ex) {
            return false;
        }
    }

    @Test
    void explicitReconciliationIsOneTimeAuditedAndValidated() {
        material.setAvailableStock(null);
        Reconciliation audit = tx.execute(s -> service.reconcileMaterial(1, new ReconciliationRequest(new BigDecimal("4.25"))));
        assertThat(audit.reconciledBy()).isEqualTo("auditor");
        assertThat(material.getAvailableStock()).isEqualByComparingTo("4.25");
        assertThat(
            jdbc.queryForObject("select previous_value_known from material_stock_reconciliation where id=?", Boolean.class, audit.id())
        ).isFalse();
        assertThat(
            jdbc.queryForObject("select previous_quantity from material_stock_reconciliation where id=?", BigDecimal.class, audit.id())
        ).isNull();
        assertThatThrownBy(() -> tx.execute(s -> service.reconcileMaterial(1, new ReconciliationRequest(BigDecimal.ZERO)))).isInstanceOf(
            ResponseStatusException.class
        );
        procurement.setInstocked(null);
        assertThatThrownBy(() ->
            tx.execute(s -> service.reconcileProcurement(2, new ReconciliationRequest(new BigDecimal("5.01"))))
        ).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() ->
            tx.execute(s -> service.reconcileProcurement(2, new ReconciliationRequest(new BigDecimal("0.001"))))
        ).isInstanceOf(ResponseStatusException.class);
        tx.execute(s -> service.reconcileProcurement(2, new ReconciliationRequest(new BigDecimal("2"))));
        assertThat(procurement.getInstocked()).isEqualByComparingTo("2");
        assertThat(jdbc.queryForObject("select count(*) from material_stock_reconciliation", Long.class)).isEqualTo(2);
    }

    @Test
    void reconciliationRejectsMaterialWithAnyDraftStockRecord() {
        draft("COUNT", line(location, "0", null));
        material.setAvailableStock(null);
        assertThatThrownBy(() -> tx.execute(s -> service.reconcileMaterial(1, new ReconciliationRequest(BigDecimal.ONE)))).isInstanceOf(
            ResponseStatusException.class
        );
        assertThat(material.getAvailableStock()).isNull();
        assertThat(jdbc.queryForObject("select count(*) from material_stock_reconciliation", Long.class)).isZero();
    }

    @Test
    void reconciliationRequiresAuthenticatedActorAndKnownOrderedQuantity() {
        procurement.setInstocked(null);
        procurement.setQuantity(null);
        assertThatThrownBy(() -> tx.execute(s -> service.reconcileProcurement(2, new ReconciliationRequest(BigDecimal.ONE)))).isInstanceOf(
            ResponseStatusException.class
        );
        material.setAvailableStock(null);
        SecurityContextHolder.clearContext();
        assertThatThrownBy(() -> tx.execute(s -> service.reconcileMaterial(1, new ReconciliationRequest(BigDecimal.ONE)))).isInstanceOf(
            org.springframework.security.access.AccessDeniedException.class
        );
        assertThat(material.getAvailableStock()).isNull();
    }

    @Test
    void referencedProcurementMaterialCannotBeChanged() {
        draft("RECEIPT", line(location, "1", 2L));
        ProcurementInformationDTO update = new ProcurementInformationDTO();
        update.setId(2L);
        update.setQuantity(new BigDecimal("5"));
        update.setInstocked(BigDecimal.ZERO);
        MaterialInventoryDTO other = new MaterialInventoryDTO();
        other.setId(3L);
        update.setMaterialInventory(other);
        assertThatThrownBy(() -> tx.executeWithoutResult(s -> guard.updateProcurement(update, false))).isInstanceOf(
            ResponseStatusException.class
        );
    }

    @Test
    void locationMoveIsRejectedAfterReferenceButOtherUpdatesWork() {
        tx.execute(s -> service.saveLocation(otherLocation, new Location(null, "B", null, 2L)));
        draft("ISSUE", line(location, "1", null));
        assertThatThrownBy(() -> tx.execute(s -> service.saveLocation(location, new Location(null, "A", null, 2L)))).isInstanceOf(
            ResponseStatusException.class
        );
        tx.execute(s -> service.saveLocation(location, new Location(null, "A", "renamed", 1L)));
        assertThat(jdbc.queryForObject("select warehouse_id from stock_location where id=?", Long.class, location)).isEqualTo(1);
    }

    @Test
    void locationMoveWaitsForConcurrentDraftThenSeesReference() throws Exception {
        CountDownLatch created = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var create = pool.submit(() ->
                tx.execute(s -> {
                    Document doc = service.saveDocument(null, new Document(null, "ISSUE", null, List.of(line(location, "1", null))));
                    created.countDown();
                    try {
                        if (!release.await(10, TimeUnit.SECONDS)) throw new IllegalStateException("timeout");
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException(ex);
                    }
                    return doc;
                })
            );
            assertThat(created.await(10, TimeUnit.SECONDS)).isTrue();
            var move = pool.submit(() -> tx.execute(s -> service.saveLocation(location, new Location(null, "A", null, 2L))));
            release.countDown();
            assertThat(create.get(10, TimeUnit.SECONDS)).isNotNull();
            assertThatThrownBy(() -> move.get(10, TimeUnit.SECONDS)).hasCauseInstanceOf(ResponseStatusException.class);
        }
    }
}

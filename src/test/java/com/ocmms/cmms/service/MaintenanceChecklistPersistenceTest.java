package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.domain.MaintenanceChecklist;
import com.ocmms.cmms.domain.MaintenanceChecklistArchive;
import com.ocmms.cmms.domain.MaintenanceChecklistItem;
import com.ocmms.cmms.domain.MaintenanceChecklistItem.RestorationStatus;
import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.repository.MaintenanceChecklistArchiveRepository;
import com.ocmms.cmms.repository.MaintenanceChecklistRepository;
import com.ocmms.cmms.service.MaintenanceChecklistService.Draft;
import com.ocmms.cmms.service.MaintenanceChecklistService.Item;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

class MaintenanceChecklistPersistenceTest {

    @Test
    void persistsItemsAndArchiveUsingTheMigrationSchema() throws Exception {
        var source = new DriverManagerDataSource("jdbc:h2:mem:checklist_jpa;DB_CLOSE_DELAY=-1", "sa", "");
        try (var connection = source.getConnection()) {
            connection.createStatement().execute("CREATE TABLE maintenance_execution (id BIGINT PRIMARY KEY)");
            connection.createStatement().execute("INSERT INTO maintenance_execution (id) VALUES (1)");
            try (
                var liquibase = new Liquibase(
                    "config/liquibase/changelog/20261207210000_maintenance_checklist.xml",
                    new ClassLoaderResourceAccessor(),
                    DatabaseFactory.getInstance().findCorrectDatabaseImplementation(new JdbcConnection(connection))
                )
            ) {
                liquibase.setChangeLogParameter("datetimeType", "timestamp");
                liquibase.setChangeLogParameter("blobType", "blob");
                liquibase.update(new Contexts(), new LabelExpression());
            }
        }
        var bean = new LocalContainerEntityManagerFactoryBean();
        bean.setDataSource(source);
        bean.setPackagesToScan("com.ocmms.cmms.domain");
        bean.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        bean.setJpaPropertyMap(
            Map.of(
                "hibernate.hbm2ddl.auto",
                "none",
                "hibernate.cache.use_second_level_cache",
                "false",
                "hibernate.physical_naming_strategy",
                "org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy"
            )
        );
        bean.afterPropertiesSet();
        try (var manager = bean.getObject().createEntityManager()) {
            manager.getTransaction().begin();
            MaintenanceChecklist checklist = new MaintenanceChecklist();
            checklist.setCreatedBy("test");
            checklist.setExecution(manager.getReference(MaintenanceExecution.class, 1L));
            MaintenanceChecklistItem item = new MaintenanceChecklistItem();
            item.setChecklist(checklist);
            item.setControlPoint("V1");
            checklist.getItems().add(item);
            MaintenanceChecklistItem secondItem = new MaintenanceChecklistItem();
            secondItem.setChecklist(checklist);
            secondItem.setControlPoint("V2");
            secondItem.setItemOrder(1);
            checklist.getItems().add(secondItem);
            manager.persist(checklist);
            MaintenanceChecklistArchive archive = new MaintenanceChecklistArchive();
            archive.setChecklist(checklist);
            archive.setFileName("scan.pdf");
            archive.setContentType("application/pdf");
            archive.setContent(new byte[] { 1, 2, 3 });
            archive.setUploadedBy("test");
            archive.setUploadedAt(Instant.now());
            manager.persist(archive);
            manager.getTransaction().commit();
            Long id = checklist.getId();
            Long archiveId = archive.getId();
            manager.clear();
            assertThat(manager.find(MaintenanceChecklist.class, id).getItems())
                .extracting(MaintenanceChecklistItem::getControlPoint)
                .containsExactly("V1", "V2");
            assertThat(manager.find(MaintenanceChecklistArchive.class, archiveId).getContent()).containsExactly(1, 2, 3);

            var repositories = new JpaRepositoryFactory(manager);
            var service = new MaintenanceChecklistService(
                repositories.getRepository(MaintenanceChecklistRepository.class),
                repositories.getRepository(MaintenanceChecklistArchiveRepository.class),
                manager
            );
            SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("test", "ignored"));
            manager.getTransaction().begin();
            var draft = service.save(
                1L,
                new Draft(
                    0,
                    List.of(
                        new Item(
                            "V2",
                            "open",
                            "closed",
                            "operator",
                            RestorationStatus.RESTORED,
                            "open",
                            "checker",
                            LocalDateTime.of(2026, 12, 7, 12, 0),
                            ""
                        )
                    )
                )
            );
            assertThat(draft.version()).isEqualTo(1);
            manager.getTransaction().commit();
            manager.clear();
            manager.getTransaction().begin();
            service.upload(1L, new MockMultipartFile("file", "page.pdf", "application/pdf", "%PDF-1.4".getBytes()));
            manager.getTransaction().commit();
            manager.clear();
            manager.getTransaction().begin();
            var completed = service.complete(1L, 1);
            assertThat(completed.completedBy()).isEqualTo("test");
            assertThat(completed.archives()).hasSize(2);
            manager.getTransaction().commit();
            manager.clear();
            assertThat(manager.find(MaintenanceChecklist.class, id).getCompletedAt()).isNotNull();
            assertThat(service.archive(1L, archiveId).content()).containsExactly(1, 2, 3);
        } finally {
            SecurityContextHolder.clearContext();
            bean.destroy();
        }
    }
}

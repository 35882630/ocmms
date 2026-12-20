package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskAttachment;
import com.ocmms.cmms.repository.WorkTaskAttachmentRepository;
import java.time.Instant;
import java.util.Map;
import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

class WorkTaskAttachmentPersistenceTest {

    @Test
    @Timeout(120)
    void migrationPersistsMetadataAndBytesAndCascadesTaskDeletion() throws Exception {
        var source = new DriverManagerDataSource("jdbc:h2:mem:work_task_attachment;DB_CLOSE_DELAY=-1", "sa", "");
        try (var connection = source.getConnection()) {
            connection.createStatement().execute("CREATE TABLE work_task (id BIGINT PRIMARY KEY)");
            connection.createStatement().execute("INSERT INTO work_task (id) VALUES (7)");
            try (
                var liquibase = new Liquibase(
                    "config/liquibase/changelog/20261210210000_work_task_attachment.xml",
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
            WorkTaskAttachment attachment = new WorkTaskAttachment();
            attachment.setWorkTask(manager.getReference(WorkTask.class, 7L));
            attachment.setFileName("scan.pdf");
            attachment.setDescription("Inspection");
            attachment.setContentType("application/pdf");
            attachment.setContent(new byte[] { 1, 2, 3 });
            attachment.setUploadedBy("operator");
            attachment.setUploadedAt(Instant.now());
            manager.persist(attachment);
            manager.getTransaction().commit();
            Long id = attachment.getId();
            manager.clear();
            var repository = new JpaRepositoryFactory(manager).getRepository(WorkTaskAttachmentRepository.class);
            assertThat(repository.findByWorkTaskIdOrderById(7L))
                .singleElement()
                .satisfies(summary -> {
                    assertThat(summary.getDescription()).isEqualTo("Inspection");
                    assertThat(summary.getUploadedBy()).isEqualTo("operator");
                });
            assertThat(repository.findByIdAndWorkTaskId(id, 7L).orElseThrow().getContent()).containsExactly(1, 2, 3);
            assertThat(repository.findByIdAndWorkTaskId(id, 8L)).isEmpty();
        } finally {
            bean.destroy();
        }
        try (var connection = source.getConnection(); var statement = connection.createStatement()) {
            statement.execute("DELETE FROM work_task WHERE id = 7");
            try (var result = statement.executeQuery("SELECT COUNT(*) FROM work_task_attachment")) {
                assertThat(result.next()).isTrue();
                assertThat(result.getInt(1)).isZero();
            }
        }
    }
}

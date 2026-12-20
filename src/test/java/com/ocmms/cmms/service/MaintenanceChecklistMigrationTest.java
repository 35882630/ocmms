package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.sql.DriverManager;
import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.junit.jupiter.api.Test;

class MaintenanceChecklistMigrationTest {

    @Test
    void createsChecklistTablesAndEnforcesTheirRelationships() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:h2:mem:checklist_migration;DB_CLOSE_DELAY=-1", "sa", "")) {
            try (var statement = connection.createStatement()) {
                statement.execute("CREATE TABLE maintenance_execution (id BIGINT PRIMARY KEY)");
                statement.execute("INSERT INTO maintenance_execution (id) VALUES (1)");
            }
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
                try (var statement = connection.createStatement()) {
                    statement.execute("INSERT INTO maintenance_checklist (id, execution_id, version, created_by) VALUES (1, 1, 0, 'test')");
                    statement.execute(
                        "INSERT INTO maintenance_checklist_item (checklist_id, item_order, restoration_status) VALUES (1, 0, 'PENDING')"
                    );
                    statement.execute(
                        "INSERT INTO maintenance_checklist_archive (checklist_id, file_name, content_type, content, uploaded_by, uploaded_at) VALUES (1, 'scan.pdf', 'application/pdf', X'25504446', 'test', CURRENT_TIMESTAMP)"
                    );
                    try (var result = statement.executeQuery("SELECT COUNT(*) FROM maintenance_checklist_item WHERE checklist_id = 1")) {
                        assertThat(result.next()).isTrue();
                        assertThat(result.getInt(1)).isEqualTo(1);
                    }
                    assertThatThrownBy(() ->
                        statement.execute("INSERT INTO maintenance_checklist (execution_id, version, created_by) VALUES (1, 0, 'test')")
                    ).isInstanceOf(java.sql.SQLException.class);
                }
            }
        }
    }
}

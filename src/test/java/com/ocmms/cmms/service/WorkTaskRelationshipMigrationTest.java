package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.sql.DriverManager;
import java.sql.SQLException;
import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.junit.jupiter.api.Test;

class WorkTaskRelationshipMigrationTest {

    @Test
    void migratesExistingReferencesAndAllowsMultipleRelationships() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:h2:mem:work_task_relationships;DB_CLOSE_DELAY=-1", "sa", "")) {
            try (var statement = connection.createStatement()) {
                statement.execute("CREATE TABLE functional_location (id BIGINT PRIMARY KEY)");
                statement.execute("CREATE TABLE equipment (id BIGINT PRIMARY KEY)");
                statement.execute(
                    "CREATE TABLE work_task (id BIGINT PRIMARY KEY, functional_location_id BIGINT, equipment_id BIGINT, " +
                        "CONSTRAINT fk_work_task__functional_location_id FOREIGN KEY (functional_location_id) REFERENCES functional_location(id), " +
                        "CONSTRAINT fk_work_task__equipment_id FOREIGN KEY (equipment_id) REFERENCES equipment(id))"
                );
                statement.execute("INSERT INTO functional_location VALUES (1), (2)");
                statement.execute("INSERT INTO equipment VALUES (3), (4)");
                statement.execute("INSERT INTO work_task VALUES (10, 1, 3), (11, NULL, 3), (12, NULL, NULL)");
            }
            try (
                var liquibase = new Liquibase(
                    "config/liquibase/changelog/20261208200000_work_task_many_to_many.xml",
                    new ClassLoaderResourceAccessor(),
                    DatabaseFactory.getInstance().findCorrectDatabaseImplementation(new JdbcConnection(connection))
                )
            ) {
                liquibase.update(new Contexts(), new LabelExpression());
                try (var statement = connection.createStatement()) {
                    try (
                        var result = statement.executeQuery(
                            "SELECT work_task_id, functional_location_id FROM rel_work_task__functional_location"
                        )
                    ) {
                        assertThat(result.next()).isTrue();
                        assertThat(result.getLong(1)).isEqualTo(10);
                        assertThat(result.getLong(2)).isEqualTo(1);
                        assertThat(result.next()).isFalse();
                    }
                    try (var result = statement.executeQuery("SELECT COUNT(*) FROM rel_work_task__equipment WHERE equipment_id = 3")) {
                        assertThat(result.next()).isTrue();
                        assertThat(result.getInt(1)).isEqualTo(2);
                    }
                    statement.execute("INSERT INTO rel_work_task__functional_location VALUES (10, 2)");
                    statement.execute("INSERT INTO rel_work_task__equipment VALUES (10, 4)");
                    assertThatThrownBy(() -> statement.execute("INSERT INTO rel_work_task__equipment VALUES (10, 4)")).isInstanceOf(
                        SQLException.class
                    );
                    assertThatThrownBy(() -> statement.execute("INSERT INTO rel_work_task__equipment VALUES (10, 999)")).isInstanceOf(
                        SQLException.class
                    );
                    assertThatThrownBy(() -> statement.executeQuery("SELECT functional_location_id FROM work_task")).isInstanceOf(
                        SQLException.class
                    );
                    assertThatThrownBy(() -> statement.executeQuery("SELECT equipment_id FROM work_task")).isInstanceOf(SQLException.class);
                }
            }
        }
    }
}

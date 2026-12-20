package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import java.util.UUID;
import javax.sql.DataSource;
import liquibase.integration.spring.SpringLiquibase;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

class MaterialStockSchemaMigrationTest {

    @Test
    void migrationPreservesLegacyDataAndCountSnapshot() throws Exception {
        DataSource ds = new DriverManagerDataSource("jdbc:h2:mem:" + UUID.randomUUID() + ";MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", "");
        JdbcTemplate jdbc = new JdbcTemplate(ds);
        jdbc.execute("create table material_inventory(id bigint primary key)");
        jdbc.execute("create table stock_location(id bigint primary key)");
        jdbc.execute("create table material_stock_document(id bigint primary key,kind varchar(16) not null,status varchar(16) not null)");
        jdbc.execute(
            "create table material_stock_line(id bigint primary key,document_id bigint not null,material_id bigint not null,location_id bigint not null,snapshot_quantity decimal(21,2),snapshot_revision bigint)"
        );
        jdbc.update("insert into material_inventory values (1)");
        jdbc.update("insert into stock_location values (2)");
        jdbc.update("insert into material_stock_document values (3,'COUNT','DRAFT'),(4,'ISSUE','REVERSED')");
        jdbc.update("insert into material_stock_line values (5,3,1,2,7.50,9)");
        SpringLiquibase migration = new SpringLiquibase();
        migration.setDataSource(ds);
        migration.setResourceLoader(new DefaultResourceLoader());
        migration.setChangeLog("classpath:config/liquibase/changelog/20261212140000_material_stock_reconciliation.xml");
        migration.setChangeLogParameters(Map.of("datetimeType", "datetime(6)"));
        migration.afterPropertiesSet();
        assertThat(
            jdbc.queryForObject(
                "select snapshot_quantity from material_stock_count_snapshot where document_id=3",
                java.math.BigDecimal.class
            )
        ).isEqualByComparingTo("7.50");
        assertThat(
            jdbc.queryForObject("select snapshot_revision from material_stock_count_snapshot where document_id=3", Long.class)
        ).isEqualTo(9);
        assertThat(jdbc.queryForObject("select status from material_stock_document where id=4", String.class)).isEqualTo("REVERSED");
        assertThat(jdbc.queryForObject("select count(*) from material_stock_reconciliation", Long.class)).isZero();
    }
}

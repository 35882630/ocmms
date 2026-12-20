package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;
import javax.sql.DataSource;
import liquibase.integration.spring.SpringLiquibase;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

class MaterialStockMenuMigrationTest {

    private DataSource database() {
        DataSource ds = new DriverManagerDataSource("jdbc:h2:mem:" + UUID.randomUUID() + ";MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", "");
        JdbcTemplate jdbc = new JdbcTemplate(ds);
        jdbc.execute("create table entity_menu_subgroup(id bigint primary key,code varchar(50) not null unique)");
        jdbc.execute(
            "create table entity_menu(id bigint auto_increment primary key,path varchar(256) not null unique,subgroup_id bigint not null,label_key varchar(200) not null,authorities varchar(2000) not null,display_order int not null,new_window boolean not null,active boolean not null,created_by varchar(50) not null)"
        );
        return ds;
    }

    private void migrate(DataSource ds) throws Exception {
        SpringLiquibase migration = new SpringLiquibase();
        migration.setDataSource(ds);
        migration.setResourceLoader(new DefaultResourceLoader());
        migration.setChangeLog("classpath:config/liquibase/changelog/20261212141000_material_stock_menu.xml");
        migration.afterPropertiesSet();
    }

    @Test
    void insertsOnlyOnceAndUsesStockSubgroup() throws Exception {
        DataSource ds = database();
        JdbcTemplate jdbc = new JdbcTemplate(ds);
        jdbc.update("insert into entity_menu_subgroup values (42,'stock')");
        migrate(ds);
        migrate(ds);
        assertThat(jdbc.queryForObject("select count(*) from entity_menu where path='/material-stock'", Long.class)).isEqualTo(1);
        assertThat(jdbc.queryForObject("select subgroup_id from entity_menu where path='/material-stock'", Long.class)).isEqualTo(42);
        assertThat(jdbc.queryForObject("select authorities from entity_menu where path='/material-stock'", String.class)).isEqualTo(
            "ROLE_USER"
        );
        assertThat(jdbc.queryForObject("select created_by from entity_menu where path='/material-stock'", String.class)).isEqualTo(
            "system"
        );
    }

    @Test
    void leavesAdministratorConfigurationUntouched() throws Exception {
        DataSource ds = database();
        JdbcTemplate jdbc = new JdbcTemplate(ds);
        jdbc.update("insert into entity_menu_subgroup values (42,'stock'),(43,'other')");
        jdbc.update(
            "insert into entity_menu(path,subgroup_id,label_key,authorities,display_order,new_window,active,created_by) values ('/material-stock',43,'custom.label','ROLE_ADMIN',99,true,false,'admin')"
        );
        migrate(ds);
        assertThat(jdbc.queryForObject("select subgroup_id from entity_menu where path='/material-stock'", Long.class)).isEqualTo(43);
        assertThat(jdbc.queryForObject("select label_key from entity_menu where path='/material-stock'", String.class)).isEqualTo(
            "custom.label"
        );
        assertThat(jdbc.queryForObject("select count(*) from entity_menu", Long.class)).isEqualTo(1);
    }

    @Test
    void doesNotInventAStockSubgroup() throws Exception {
        DataSource ds = database();
        migrate(ds);
        assertThat(new JdbcTemplate(ds).queryForObject("select count(*) from entity_menu", Long.class)).isZero();
    }
}

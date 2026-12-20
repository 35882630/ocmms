package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.repository.WorkTaskCategoryRepository;
import com.ocmms.cmms.service.criteria.WorkTaskCategoryCriteria;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import com.ocmms.cmms.service.impl.WorkTaskCategoryServiceImpl;
import com.ocmms.cmms.service.mapper.WorkTaskCategoryMapperImpl;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;
import liquibase.Contexts;
import liquibase.LabelExpression;
import liquibase.Liquibase;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

class WorkTaskCategoryVisibilityTest {

    @Test
    void migrationMakesExistingAndNewCategoriesVisibleByDefault() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:h2:mem:category_visibility_migration;DB_CLOSE_DELAY=-1", "sa", "")) {
            try (var statement = connection.createStatement()) {
                statement.execute("CREATE TABLE work_task_category (id BIGINT PRIMARY KEY)");
                statement.execute("INSERT INTO work_task_category (id) VALUES (1)");
            }
            try (
                var liquibase = new Liquibase(
                    "config/liquibase/changelog/20261208230000_work_task_category_dropdown_visibility.xml",
                    new ClassLoaderResourceAccessor(),
                    DatabaseFactory.getInstance().findCorrectDatabaseImplementation(new JdbcConnection(connection))
                )
            ) {
                liquibase.update(new Contexts(), new LabelExpression());
                try (var statement = connection.createStatement()) {
                    statement.execute("INSERT INTO work_task_category (id) VALUES (2)");
                    try (var result = statement.executeQuery("SELECT COUNT(*) FROM work_task_category WHERE show_in_dropdown = TRUE")) {
                        assertThat(result.next()).isTrue();
                        assertThat(result.getInt(1)).isEqualTo(2);
                    }
                    assertThatThrownBy(() ->
                        statement.execute("INSERT INTO work_task_category (id, show_in_dropdown) VALUES (3, NULL)")
                    ).isInstanceOf(SQLException.class);
                }
            }
        }
    }

    @Test
    void keepsVisibilityWhenOlderClientsOmitTheFieldOnUpdate() {
        var repository = mock(WorkTaskCategoryRepository.class);
        var existing = new WorkTaskCategory().id(1L).showInDropdown(false);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(WorkTaskCategory.class))).thenAnswer(invocation -> invocation.getArgument(0));
        var service = new WorkTaskCategoryServiceImpl(repository, new WorkTaskCategoryMapperImpl());
        var dto = new WorkTaskCategoryDTO();
        dto.setId(1L);
        assertThat(service.update(dto).getShowInDropdown()).isFalse();
        dto.setShowInDropdown(true);
        assertThat(service.update(dto).getShowInDropdown()).isTrue();
    }

    @Test
    void filtersDropdownResultsButPreservesExistingTaskLinks() {
        var source = new DriverManagerDataSource("jdbc:h2:mem:category_visibility_jpa;DB_CLOSE_DELAY=-1", "sa", "");
        var bean = new LocalContainerEntityManagerFactoryBean();
        bean.setDataSource(source);
        bean.setPackagesToScan("com.ocmms.cmms.domain");
        bean.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        bean.setJpaPropertyMap(
            Map.of(
                "hibernate.hbm2ddl.auto",
                "create",
                "hibernate.globally_quoted_identifiers",
                "true",
                "hibernate.cache.use_second_level_cache",
                "false",
                "hibernate.physical_naming_strategy",
                "org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy"
            )
        );
        bean.afterPropertiesSet();
        try (var manager = bean.getObject().createEntityManager()) {
            manager.getTransaction().begin();
            var visible = new WorkTaskCategory().code("visible");
            var hidden = new WorkTaskCategory().code("hidden").showInDropdown(false);
            visible.setCreatedBy("test");
            hidden.setCreatedBy("test");
            manager.persist(visible);
            manager.persist(hidden);
            var task = new WorkTask();
            task.setCreatedBy("test");
            task.addWorkTaskCategories(hidden);
            manager.persist(task);
            manager.flush();
            Long taskId = task.getId();
            manager.clear();

            var criteria = new WorkTaskCategoryCriteria();
            criteria.showInDropdown().setEquals(true);
            var specification = new WorkTaskCategoryQueryService(null, null).createSpecification(criteria);
            var builder = manager.getCriteriaBuilder();
            var query = builder.createQuery(WorkTaskCategory.class);
            var root = query.from(WorkTaskCategory.class);
            query.select(root).where(specification.toPredicate(root, query, builder));
            assertThat(manager.createQuery(query).getResultList()).extracting(WorkTaskCategory::getCode).containsExactly("visible");
            assertThat(manager.find(WorkTask.class, taskId).getWorkTaskCategorieses())
                .extracting(WorkTaskCategory::getCode)
                .containsExactly("hidden");
            manager.getTransaction().rollback();
        } finally {
            bean.destroy();
        }
    }
}

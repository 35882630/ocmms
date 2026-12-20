package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.repository.WorkTaskRepositoryWithBagRelationshipsImpl;
import com.ocmms.cmms.service.criteria.WorkTaskCriteria;
import com.ocmms.cmms.service.mapper.WorkTaskMapperImpl;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.test.util.ReflectionTestUtils;

class WorkTaskRelationshipPersistenceTest {

    @Test
    void persistsSharedRelationshipsAndFiltersWithoutDuplicatingTasks() {
        var source = new DriverManagerDataSource("jdbc:h2:mem:work_task_jpa;DB_CLOSE_DELAY=-1", "sa", "");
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
            var location1 = new FunctionalLocation().tag("L1");
            var location2 = new FunctionalLocation().tag("L2");
            var equipment1 = new Equipment().tag("E1");
            var equipment2 = new Equipment().tag("E2");
            location1.setCreatedBy("test");
            location2.setCreatedBy("test");
            equipment1.setCreatedBy("test");
            equipment2.setCreatedBy("test");
            manager.persist(location1);
            manager.persist(location2);
            manager.persist(equipment1);
            manager.persist(equipment2);
            var task1 = new WorkTask().taskNumber("T1");
            task1.setCreatedBy("test");
            task1.addFunctionalLocation(location1).addFunctionalLocation(location2);
            task1.addEquipment(equipment1).addEquipment(equipment2);
            var task2 = new WorkTask().taskNumber("T2");
            task2.setCreatedBy("test");
            task2.addFunctionalLocation(location1).addEquipment(equipment1);
            manager.persist(task1);
            manager.persist(task2);
            manager.flush();
            Long task1Id = task1.getId();
            Long location1Id = location1.getId();
            Long location2Id = location2.getId();
            Long equipment1Id = equipment1.getId();
            Long equipment2Id = equipment2.getId();
            manager.clear();

            var loaded = manager.find(WorkTask.class, task1Id);
            assertThat(loaded.getFunctionalLocations()).hasSize(2);
            assertThat(loaded.getEquipments()).hasSize(2);

            var criteria = new WorkTaskCriteria();
            criteria.functionalLocationId().setIn(List.of(location1Id, location2Id));
            criteria.equipmentId().setIn(List.of(equipment1Id, equipment2Id));
            var specification = new WorkTaskQueryService(null, null).createSpecification(criteria);
            var builder = manager.getCriteriaBuilder();
            var query = builder.createQuery(WorkTask.class);
            var root = query.from(WorkTask.class);
            query.select(root).where(specification.toPredicate(root, query, builder));
            assertThat(query.isDistinct()).isTrue();
            assertThat(manager.createQuery(query).getResultList()).hasSize(2);

            var countQuery = builder.createQuery(Long.class);
            var countRoot = countQuery.from(WorkTask.class);
            var predicate = specification.toPredicate(countRoot, countQuery, builder);
            countQuery.select(builder.countDistinct(countRoot)).where(predicate);
            assertThat(manager.createQuery(countQuery).getSingleResult()).isEqualTo(2L);

            manager.clear();
            var tasks = manager.createQuery("select t from WorkTask t order by t.taskNumber", WorkTask.class).getResultList();
            var eagerRepository = new WorkTaskRepositoryWithBagRelationshipsImpl();
            ReflectionTestUtils.setField(eagerRepository, "entityManager", manager);
            eagerRepository.fetchBagRelationships(tasks);
            manager.clear();
            var mapped = tasks.stream().map(new WorkTaskMapperImpl()::toDto).toList();
            assertThat(mapped)
                .extracting(dto -> dto.getTaskNumber())
                .containsExactly("T1", "T2");
            assertThat(mapped.get(0).getFunctionalLocations()).hasSize(2);
            assertThat(mapped.get(0).getEquipments()).hasSize(2);
            manager.getTransaction().rollback();
        } finally {
            bean.destroy();
        }
    }
}

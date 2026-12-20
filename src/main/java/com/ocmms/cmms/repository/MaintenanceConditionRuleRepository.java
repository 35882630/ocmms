package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceConditionRule;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaintenanceConditionRule entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaintenanceConditionRuleRepository extends JpaRepository<MaintenanceConditionRule, Long> {
    default Optional<MaintenanceConditionRule> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaintenanceConditionRule> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaintenanceConditionRule> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select maintenanceConditionRule from MaintenanceConditionRule maintenanceConditionRule left join fetch maintenanceConditionRule.standard left join fetch maintenanceConditionRule.otTagConfiguration",
        countQuery = "select count(maintenanceConditionRule) from MaintenanceConditionRule maintenanceConditionRule"
    )
    Page<MaintenanceConditionRule> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select maintenanceConditionRule from MaintenanceConditionRule maintenanceConditionRule left join fetch maintenanceConditionRule.standard left join fetch maintenanceConditionRule.otTagConfiguration"
    )
    List<MaintenanceConditionRule> findAllWithToOneRelationships();

    @Query(
        "select maintenanceConditionRule from MaintenanceConditionRule maintenanceConditionRule left join fetch maintenanceConditionRule.standard left join fetch maintenanceConditionRule.otTagConfiguration where maintenanceConditionRule.id =:id"
    )
    Optional<MaintenanceConditionRule> findOneWithToOneRelationships(@Param("id") Long id);
}

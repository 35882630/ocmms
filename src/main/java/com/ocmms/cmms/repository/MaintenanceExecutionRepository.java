package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceExecution;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaintenanceExecution entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaintenanceExecutionRepository extends JpaRepository<MaintenanceExecution, Long> {
    default Optional<MaintenanceExecution> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaintenanceExecution> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaintenanceExecution> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select maintenanceExecution from MaintenanceExecution maintenanceExecution left join fetch maintenanceExecution.plan left join fetch maintenanceExecution.executedBy",
        countQuery = "select count(maintenanceExecution) from MaintenanceExecution maintenanceExecution"
    )
    Page<MaintenanceExecution> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select maintenanceExecution from MaintenanceExecution maintenanceExecution left join fetch maintenanceExecution.plan left join fetch maintenanceExecution.executedBy"
    )
    List<MaintenanceExecution> findAllWithToOneRelationships();

    @Query(
        "select maintenanceExecution from MaintenanceExecution maintenanceExecution left join fetch maintenanceExecution.plan left join fetch maintenanceExecution.executedBy where maintenanceExecution.id =:id"
    )
    Optional<MaintenanceExecution> findOneWithToOneRelationships(@Param("id") Long id);
}

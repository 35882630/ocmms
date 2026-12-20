package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceExecutionItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaintenanceExecutionItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaintenanceExecutionItemRepository extends JpaRepository<MaintenanceExecutionItem, Long> {
    default Optional<MaintenanceExecutionItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaintenanceExecutionItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaintenanceExecutionItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select maintenanceExecutionItem from MaintenanceExecutionItem maintenanceExecutionItem left join fetch maintenanceExecutionItem.execution left join fetch maintenanceExecutionItem.inspectionStandardItem left join fetch maintenanceExecutionItem.maintenanceStandardItem left join fetch maintenanceExecutionItem.overhaulStandardStep",
        countQuery = "select count(maintenanceExecutionItem) from MaintenanceExecutionItem maintenanceExecutionItem"
    )
    Page<MaintenanceExecutionItem> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select maintenanceExecutionItem from MaintenanceExecutionItem maintenanceExecutionItem left join fetch maintenanceExecutionItem.execution left join fetch maintenanceExecutionItem.inspectionStandardItem left join fetch maintenanceExecutionItem.maintenanceStandardItem left join fetch maintenanceExecutionItem.overhaulStandardStep"
    )
    List<MaintenanceExecutionItem> findAllWithToOneRelationships();

    @Query(
        "select maintenanceExecutionItem from MaintenanceExecutionItem maintenanceExecutionItem left join fetch maintenanceExecutionItem.execution left join fetch maintenanceExecutionItem.inspectionStandardItem left join fetch maintenanceExecutionItem.maintenanceStandardItem left join fetch maintenanceExecutionItem.overhaulStandardStep where maintenanceExecutionItem.id =:id"
    )
    Optional<MaintenanceExecutionItem> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaintenanceStandardItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaintenanceStandardItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaintenanceStandardItemRepository extends JpaRepository<MaintenanceStandardItem, Long> {
    default Optional<MaintenanceStandardItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaintenanceStandardItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaintenanceStandardItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select maintenanceStandardItem from MaintenanceStandardItem maintenanceStandardItem left join fetch maintenanceStandardItem.standard",
        countQuery = "select count(maintenanceStandardItem) from MaintenanceStandardItem maintenanceStandardItem"
    )
    Page<MaintenanceStandardItem> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select maintenanceStandardItem from MaintenanceStandardItem maintenanceStandardItem left join fetch maintenanceStandardItem.standard"
    )
    List<MaintenanceStandardItem> findAllWithToOneRelationships();

    @Query(
        "select maintenanceStandardItem from MaintenanceStandardItem maintenanceStandardItem left join fetch maintenanceStandardItem.standard where maintenanceStandardItem.id =:id"
    )
    Optional<MaintenanceStandardItem> findOneWithToOneRelationships(@Param("id") Long id);
}

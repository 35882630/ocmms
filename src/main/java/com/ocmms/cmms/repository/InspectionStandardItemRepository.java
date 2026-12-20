package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.InspectionStandardItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the InspectionStandardItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface InspectionStandardItemRepository extends JpaRepository<InspectionStandardItem, Long> {
    default Optional<InspectionStandardItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<InspectionStandardItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<InspectionStandardItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select inspectionStandardItem from InspectionStandardItem inspectionStandardItem left join fetch inspectionStandardItem.standard",
        countQuery = "select count(inspectionStandardItem) from InspectionStandardItem inspectionStandardItem"
    )
    Page<InspectionStandardItem> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select inspectionStandardItem from InspectionStandardItem inspectionStandardItem left join fetch inspectionStandardItem.standard"
    )
    List<InspectionStandardItem> findAllWithToOneRelationships();

    @Query(
        "select inspectionStandardItem from InspectionStandardItem inspectionStandardItem left join fetch inspectionStandardItem.standard where inspectionStandardItem.id =:id"
    )
    Optional<InspectionStandardItem> findOneWithToOneRelationships(@Param("id") Long id);
}

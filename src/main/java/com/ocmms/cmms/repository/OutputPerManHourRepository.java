package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OutputPerManHour;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OutputPerManHour entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OutputPerManHourRepository extends JpaRepository<OutputPerManHour, Long>, JpaSpecificationExecutor<OutputPerManHour> {
    default Optional<OutputPerManHour> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OutputPerManHour> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OutputPerManHour> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select outputPerManHour from OutputPerManHour outputPerManHour left join fetch outputPerManHour.uom left join fetch outputPerManHour.dashboardSubTopic",
        countQuery = "select count(outputPerManHour) from OutputPerManHour outputPerManHour"
    )
    Page<OutputPerManHour> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select outputPerManHour from OutputPerManHour outputPerManHour left join fetch outputPerManHour.uom left join fetch outputPerManHour.dashboardSubTopic"
    )
    List<OutputPerManHour> findAllWithToOneRelationships();

    @Query(
        "select outputPerManHour from OutputPerManHour outputPerManHour left join fetch outputPerManHour.uom left join fetch outputPerManHour.dashboardSubTopic where outputPerManHour.id =:id"
    )
    Optional<OutputPerManHour> findOneWithToOneRelationships(@Param("id") Long id);
}

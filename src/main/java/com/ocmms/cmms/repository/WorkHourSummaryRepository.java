package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkHourSummary;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkHourSummary entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WorkHourSummaryRepository extends JpaRepository<WorkHourSummary, Long>, JpaSpecificationExecutor<WorkHourSummary> {
    default Optional<WorkHourSummary> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WorkHourSummary> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WorkHourSummary> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select workHourSummary from WorkHourSummary workHourSummary left join fetch workHourSummary.member left join fetch workHourSummary.plantSection",
        countQuery = "select count(workHourSummary) from WorkHourSummary workHourSummary"
    )
    Page<WorkHourSummary> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select workHourSummary from WorkHourSummary workHourSummary left join fetch workHourSummary.member left join fetch workHourSummary.plantSection"
    )
    List<WorkHourSummary> findAllWithToOneRelationships();

    @Query(
        "select workHourSummary from WorkHourSummary workHourSummary left join fetch workHourSummary.member left join fetch workHourSummary.plantSection where workHourSummary.id =:id"
    )
    Optional<WorkHourSummary> findOneWithToOneRelationships(@Param("id") Long id);
}

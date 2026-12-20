package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProjectSummary;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectSummary entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProjectSummaryRepository extends JpaRepository<ProjectSummary, Long>, JpaSpecificationExecutor<ProjectSummary> {
    default Optional<ProjectSummary> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProjectSummary> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProjectSummary> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select projectSummary from ProjectSummary projectSummary left join fetch projectSummary.project left join fetch projectSummary.reportedBy",
        countQuery = "select count(projectSummary) from ProjectSummary projectSummary"
    )
    Page<ProjectSummary> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select projectSummary from ProjectSummary projectSummary left join fetch projectSummary.project left join fetch projectSummary.reportedBy"
    )
    List<ProjectSummary> findAllWithToOneRelationships();

    @Query(
        "select projectSummary from ProjectSummary projectSummary left join fetch projectSummary.project left join fetch projectSummary.reportedBy where projectSummary.id =:id"
    )
    Optional<ProjectSummary> findOneWithToOneRelationships(@Param("id") Long id);
}

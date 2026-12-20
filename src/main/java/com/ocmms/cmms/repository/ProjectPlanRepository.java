package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProjectPlan;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectPlan entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProjectPlanRepository extends JpaRepository<ProjectPlan, Long>, JpaSpecificationExecutor<ProjectPlan> {
    default Optional<ProjectPlan> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProjectPlan> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProjectPlan> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select projectPlan from ProjectPlan projectPlan left join fetch projectPlan.project left join fetch projectPlan.approvedBy",
        countQuery = "select count(projectPlan) from ProjectPlan projectPlan"
    )
    Page<ProjectPlan> findAllWithToOneRelationships(Pageable pageable);

    @Query("select projectPlan from ProjectPlan projectPlan left join fetch projectPlan.project left join fetch projectPlan.approvedBy")
    List<ProjectPlan> findAllWithToOneRelationships();

    @Query(
        "select projectPlan from ProjectPlan projectPlan left join fetch projectPlan.project left join fetch projectPlan.approvedBy where projectPlan.id =:id"
    )
    Optional<ProjectPlan> findOneWithToOneRelationships(@Param("id") Long id);
}

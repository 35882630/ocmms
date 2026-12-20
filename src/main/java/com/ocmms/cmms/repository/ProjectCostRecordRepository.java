package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProjectCostRecord;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectCostRecord entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProjectCostRecordRepository extends JpaRepository<ProjectCostRecord, Long>, JpaSpecificationExecutor<ProjectCostRecord> {
    default Optional<ProjectCostRecord> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProjectCostRecord> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProjectCostRecord> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select projectCostRecord from ProjectCostRecord projectCostRecord left join fetch projectCostRecord.project left join fetch projectCostRecord.projectTask left join fetch projectCostRecord.resourceAllocation left join fetch projectCostRecord.currency left join fetch projectCostRecord.approvedBy",
        countQuery = "select count(projectCostRecord) from ProjectCostRecord projectCostRecord"
    )
    Page<ProjectCostRecord> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select projectCostRecord from ProjectCostRecord projectCostRecord left join fetch projectCostRecord.project left join fetch projectCostRecord.projectTask left join fetch projectCostRecord.resourceAllocation left join fetch projectCostRecord.currency left join fetch projectCostRecord.approvedBy"
    )
    List<ProjectCostRecord> findAllWithToOneRelationships();

    @Query(
        "select projectCostRecord from ProjectCostRecord projectCostRecord left join fetch projectCostRecord.project left join fetch projectCostRecord.projectTask left join fetch projectCostRecord.resourceAllocation left join fetch projectCostRecord.currency left join fetch projectCostRecord.approvedBy where projectCostRecord.id =:id"
    )
    Optional<ProjectCostRecord> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProjectResourceAllocation;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectResourceAllocation entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProjectResourceAllocationRepository
    extends JpaRepository<ProjectResourceAllocation, Long>, JpaSpecificationExecutor<ProjectResourceAllocation>
{
    default Optional<ProjectResourceAllocation> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProjectResourceAllocation> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProjectResourceAllocation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select projectResourceAllocation from ProjectResourceAllocation projectResourceAllocation left join fetch projectResourceAllocation.project left join fetch projectResourceAllocation.projectTask left join fetch projectResourceAllocation.member left join fetch projectResourceAllocation.equipment left join fetch projectResourceAllocation.materialInventory",
        countQuery = "select count(projectResourceAllocation) from ProjectResourceAllocation projectResourceAllocation"
    )
    Page<ProjectResourceAllocation> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select projectResourceAllocation from ProjectResourceAllocation projectResourceAllocation left join fetch projectResourceAllocation.project left join fetch projectResourceAllocation.projectTask left join fetch projectResourceAllocation.member left join fetch projectResourceAllocation.equipment left join fetch projectResourceAllocation.materialInventory"
    )
    List<ProjectResourceAllocation> findAllWithToOneRelationships();

    @Query(
        "select projectResourceAllocation from ProjectResourceAllocation projectResourceAllocation left join fetch projectResourceAllocation.project left join fetch projectResourceAllocation.projectTask left join fetch projectResourceAllocation.member left join fetch projectResourceAllocation.equipment left join fetch projectResourceAllocation.materialInventory where projectResourceAllocation.id =:id"
    )
    Optional<ProjectResourceAllocation> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkAtHeightPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkAtHeightPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WorkAtHeightPermitRepository extends JpaRepository<WorkAtHeightPermit, Long> {
    default Optional<WorkAtHeightPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WorkAtHeightPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WorkAtHeightPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select workAtHeightPermit from WorkAtHeightPermit workAtHeightPermit left join fetch workAtHeightPermit.workPermit",
        countQuery = "select count(workAtHeightPermit) from WorkAtHeightPermit workAtHeightPermit"
    )
    Page<WorkAtHeightPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select workAtHeightPermit from WorkAtHeightPermit workAtHeightPermit left join fetch workAtHeightPermit.workPermit")
    List<WorkAtHeightPermit> findAllWithToOneRelationships();

    @Query(
        "select workAtHeightPermit from WorkAtHeightPermit workAtHeightPermit left join fetch workAtHeightPermit.workPermit where workAtHeightPermit.id =:id"
    )
    Optional<WorkAtHeightPermit> findOneWithToOneRelationships(@Param("id") Long id);
}

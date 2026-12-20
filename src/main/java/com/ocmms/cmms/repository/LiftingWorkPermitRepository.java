package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LiftingWorkPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LiftingWorkPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface LiftingWorkPermitRepository extends JpaRepository<LiftingWorkPermit, Long> {
    default Optional<LiftingWorkPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<LiftingWorkPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<LiftingWorkPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select liftingWorkPermit from LiftingWorkPermit liftingWorkPermit left join fetch liftingWorkPermit.workPermit",
        countQuery = "select count(liftingWorkPermit) from LiftingWorkPermit liftingWorkPermit"
    )
    Page<LiftingWorkPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select liftingWorkPermit from LiftingWorkPermit liftingWorkPermit left join fetch liftingWorkPermit.workPermit")
    List<LiftingWorkPermit> findAllWithToOneRelationships();

    @Query(
        "select liftingWorkPermit from LiftingWorkPermit liftingWorkPermit left join fetch liftingWorkPermit.workPermit where liftingWorkPermit.id =:id"
    )
    Optional<LiftingWorkPermit> findOneWithToOneRelationships(@Param("id") Long id);
}

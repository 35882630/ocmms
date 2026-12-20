package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ConfinedSpacePermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ConfinedSpacePermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ConfinedSpacePermitRepository extends JpaRepository<ConfinedSpacePermit, Long> {
    default Optional<ConfinedSpacePermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ConfinedSpacePermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ConfinedSpacePermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select confinedSpacePermit from ConfinedSpacePermit confinedSpacePermit left join fetch confinedSpacePermit.workPermit",
        countQuery = "select count(confinedSpacePermit) from ConfinedSpacePermit confinedSpacePermit"
    )
    Page<ConfinedSpacePermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select confinedSpacePermit from ConfinedSpacePermit confinedSpacePermit left join fetch confinedSpacePermit.workPermit")
    List<ConfinedSpacePermit> findAllWithToOneRelationships();

    @Query(
        "select confinedSpacePermit from ConfinedSpacePermit confinedSpacePermit left join fetch confinedSpacePermit.workPermit where confinedSpacePermit.id =:id"
    )
    Optional<ConfinedSpacePermit> findOneWithToOneRelationships(@Param("id") Long id);
}

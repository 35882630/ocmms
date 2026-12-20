package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ExcavationPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ExcavationPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ExcavationPermitRepository extends JpaRepository<ExcavationPermit, Long> {
    default Optional<ExcavationPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ExcavationPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ExcavationPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select excavationPermit from ExcavationPermit excavationPermit left join fetch excavationPermit.workPermit",
        countQuery = "select count(excavationPermit) from ExcavationPermit excavationPermit"
    )
    Page<ExcavationPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select excavationPermit from ExcavationPermit excavationPermit left join fetch excavationPermit.workPermit")
    List<ExcavationPermit> findAllWithToOneRelationships();

    @Query(
        "select excavationPermit from ExcavationPermit excavationPermit left join fetch excavationPermit.workPermit where excavationPermit.id =:id"
    )
    Optional<ExcavationPermit> findOneWithToOneRelationships(@Param("id") Long id);
}

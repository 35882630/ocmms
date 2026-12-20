package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OverhaulStandardStep;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OverhaulStandardStep entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OverhaulStandardStepRepository extends JpaRepository<OverhaulStandardStep, Long> {
    default Optional<OverhaulStandardStep> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OverhaulStandardStep> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OverhaulStandardStep> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select overhaulStandardStep from OverhaulStandardStep overhaulStandardStep left join fetch overhaulStandardStep.standard",
        countQuery = "select count(overhaulStandardStep) from OverhaulStandardStep overhaulStandardStep"
    )
    Page<OverhaulStandardStep> findAllWithToOneRelationships(Pageable pageable);

    @Query("select overhaulStandardStep from OverhaulStandardStep overhaulStandardStep left join fetch overhaulStandardStep.standard")
    List<OverhaulStandardStep> findAllWithToOneRelationships();

    @Query(
        "select overhaulStandardStep from OverhaulStandardStep overhaulStandardStep left join fetch overhaulStandardStep.standard where overhaulStandardStep.id =:id"
    )
    Optional<OverhaulStandardStep> findOneWithToOneRelationships(@Param("id") Long id);
}

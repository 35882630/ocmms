package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EffectiveCapability;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EffectiveCapability entity.
 */
@Repository
@JaversSpringDataAuditable
public interface EffectiveCapabilityRepository
    extends JpaRepository<EffectiveCapability, Long>, JpaSpecificationExecutor<EffectiveCapability>
{
    default Optional<EffectiveCapability> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<EffectiveCapability> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<EffectiveCapability> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select effectiveCapability from EffectiveCapability effectiveCapability left join fetch effectiveCapability.uom left join fetch effectiveCapability.dashboardSubTopic",
        countQuery = "select count(effectiveCapability) from EffectiveCapability effectiveCapability"
    )
    Page<EffectiveCapability> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select effectiveCapability from EffectiveCapability effectiveCapability left join fetch effectiveCapability.uom left join fetch effectiveCapability.dashboardSubTopic"
    )
    List<EffectiveCapability> findAllWithToOneRelationships();

    @Query(
        "select effectiveCapability from EffectiveCapability effectiveCapability left join fetch effectiveCapability.uom left join fetch effectiveCapability.dashboardSubTopic where effectiveCapability.id =:id"
    )
    Optional<EffectiveCapability> findOneWithToOneRelationships(@Param("id") Long id);
}

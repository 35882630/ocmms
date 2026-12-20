package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WaterIntensity;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WaterIntensity entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WaterIntensityRepository extends JpaRepository<WaterIntensity, Long>, JpaSpecificationExecutor<WaterIntensity> {
    default Optional<WaterIntensity> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WaterIntensity> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WaterIntensity> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select waterIntensity from WaterIntensity waterIntensity left join fetch waterIntensity.plantSection left join fetch waterIntensity.uom left join fetch waterIntensity.dashboardSubTopic",
        countQuery = "select count(waterIntensity) from WaterIntensity waterIntensity"
    )
    Page<WaterIntensity> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select waterIntensity from WaterIntensity waterIntensity left join fetch waterIntensity.plantSection left join fetch waterIntensity.uom left join fetch waterIntensity.dashboardSubTopic"
    )
    List<WaterIntensity> findAllWithToOneRelationships();

    @Query(
        "select waterIntensity from WaterIntensity waterIntensity left join fetch waterIntensity.plantSection left join fetch waterIntensity.uom left join fetch waterIntensity.dashboardSubTopic where waterIntensity.id =:id"
    )
    Optional<WaterIntensity> findOneWithToOneRelationships(@Param("id") Long id);
}

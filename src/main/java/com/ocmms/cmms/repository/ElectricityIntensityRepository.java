package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ElectricityIntensity;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ElectricityIntensity entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ElectricityIntensityRepository
    extends JpaRepository<ElectricityIntensity, Long>, JpaSpecificationExecutor<ElectricityIntensity>
{
    default Optional<ElectricityIntensity> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ElectricityIntensity> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ElectricityIntensity> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select electricityIntensity from ElectricityIntensity electricityIntensity left join fetch electricityIntensity.plantSection left join fetch electricityIntensity.uom left join fetch electricityIntensity.dashboardSubTopic",
        countQuery = "select count(electricityIntensity) from ElectricityIntensity electricityIntensity"
    )
    Page<ElectricityIntensity> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select electricityIntensity from ElectricityIntensity electricityIntensity left join fetch electricityIntensity.plantSection left join fetch electricityIntensity.uom left join fetch electricityIntensity.dashboardSubTopic"
    )
    List<ElectricityIntensity> findAllWithToOneRelationships();

    @Query(
        "select electricityIntensity from ElectricityIntensity electricityIntensity left join fetch electricityIntensity.plantSection left join fetch electricityIntensity.uom left join fetch electricityIntensity.dashboardSubTopic where electricityIntensity.id =:id"
    )
    Optional<ElectricityIntensity> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ElectricityConsumption;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ElectricityConsumption entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ElectricityConsumptionRepository
    extends JpaRepository<ElectricityConsumption, Long>, JpaSpecificationExecutor<ElectricityConsumption>
{
    default Optional<ElectricityConsumption> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ElectricityConsumption> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ElectricityConsumption> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select electricityConsumption from ElectricityConsumption electricityConsumption left join fetch electricityConsumption.meter left join fetch electricityConsumption.plantSection left join fetch electricityConsumption.uom left join fetch electricityConsumption.dashboardSubTopic",
        countQuery = "select count(electricityConsumption) from ElectricityConsumption electricityConsumption"
    )
    Page<ElectricityConsumption> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select electricityConsumption from ElectricityConsumption electricityConsumption left join fetch electricityConsumption.meter left join fetch electricityConsumption.plantSection left join fetch electricityConsumption.uom left join fetch electricityConsumption.dashboardSubTopic"
    )
    List<ElectricityConsumption> findAllWithToOneRelationships();

    @Query(
        "select electricityConsumption from ElectricityConsumption electricityConsumption left join fetch electricityConsumption.meter left join fetch electricityConsumption.plantSection left join fetch electricityConsumption.uom left join fetch electricityConsumption.dashboardSubTopic where electricityConsumption.id =:id"
    )
    Optional<ElectricityConsumption> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WaterConsumption;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WaterConsumption entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WaterConsumptionRepository extends JpaRepository<WaterConsumption, Long>, JpaSpecificationExecutor<WaterConsumption> {
    default Optional<WaterConsumption> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WaterConsumption> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WaterConsumption> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select waterConsumption from WaterConsumption waterConsumption left join fetch waterConsumption.meter left join fetch waterConsumption.unit",
        countQuery = "select count(waterConsumption) from WaterConsumption waterConsumption"
    )
    Page<WaterConsumption> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select waterConsumption from WaterConsumption waterConsumption left join fetch waterConsumption.meter left join fetch waterConsumption.unit"
    )
    List<WaterConsumption> findAllWithToOneRelationships();

    @Query(
        "select waterConsumption from WaterConsumption waterConsumption left join fetch waterConsumption.meter left join fetch waterConsumption.unit where waterConsumption.id =:id"
    )
    Optional<WaterConsumption> findOneWithToOneRelationships(@Param("id") Long id);
}

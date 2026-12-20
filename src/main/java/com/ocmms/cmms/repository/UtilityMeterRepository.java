package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.UtilityMeter;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the UtilityMeter entity.
 */
@Repository
@JaversSpringDataAuditable
public interface UtilityMeterRepository extends JpaRepository<UtilityMeter, Long>, JpaSpecificationExecutor<UtilityMeter> {
    default Optional<UtilityMeter> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<UtilityMeter> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<UtilityMeter> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select utilityMeter from UtilityMeter utilityMeter left join fetch utilityMeter.unit left join fetch utilityMeter.plantSection left join fetch utilityMeter.functionalLocation",
        countQuery = "select count(utilityMeter) from UtilityMeter utilityMeter"
    )
    Page<UtilityMeter> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select utilityMeter from UtilityMeter utilityMeter left join fetch utilityMeter.unit left join fetch utilityMeter.plantSection left join fetch utilityMeter.functionalLocation"
    )
    List<UtilityMeter> findAllWithToOneRelationships();

    @Query(
        "select utilityMeter from UtilityMeter utilityMeter left join fetch utilityMeter.unit left join fetch utilityMeter.plantSection left join fetch utilityMeter.functionalLocation where utilityMeter.id =:id"
    )
    Optional<UtilityMeter> findOneWithToOneRelationships(@Param("id") Long id);
}

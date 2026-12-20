package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.QualityRate;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the QualityRate entity.
 */
@Repository
@JaversSpringDataAuditable
public interface QualityRateRepository extends JpaRepository<QualityRate, Long>, JpaSpecificationExecutor<QualityRate> {
    default Optional<QualityRate> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<QualityRate> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<QualityRate> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select qualityRate from QualityRate qualityRate left join fetch qualityRate.uom left join fetch qualityRate.dashboardSubTopic",
        countQuery = "select count(qualityRate) from QualityRate qualityRate"
    )
    Page<QualityRate> findAllWithToOneRelationships(Pageable pageable);

    @Query("select qualityRate from QualityRate qualityRate left join fetch qualityRate.uom left join fetch qualityRate.dashboardSubTopic")
    List<QualityRate> findAllWithToOneRelationships();

    @Query(
        "select qualityRate from QualityRate qualityRate left join fetch qualityRate.uom left join fetch qualityRate.dashboardSubTopic where qualityRate.id =:id"
    )
    Optional<QualityRate> findOneWithToOneRelationships(@Param("id") Long id);
}

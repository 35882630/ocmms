package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EhssRate;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EhssRate entity.
 */
@Repository
@JaversSpringDataAuditable
public interface EhssRateRepository extends JpaRepository<EhssRate, Long>, JpaSpecificationExecutor<EhssRate> {
    default Optional<EhssRate> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<EhssRate> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<EhssRate> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select ehssRate from EhssRate ehssRate left join fetch ehssRate.uom left join fetch ehssRate.dashboardSubTopic",
        countQuery = "select count(ehssRate) from EhssRate ehssRate"
    )
    Page<EhssRate> findAllWithToOneRelationships(Pageable pageable);

    @Query("select ehssRate from EhssRate ehssRate left join fetch ehssRate.uom left join fetch ehssRate.dashboardSubTopic")
    List<EhssRate> findAllWithToOneRelationships();

    @Query(
        "select ehssRate from EhssRate ehssRate left join fetch ehssRate.uom left join fetch ehssRate.dashboardSubTopic where ehssRate.id =:id"
    )
    Optional<EhssRate> findOneWithToOneRelationships(@Param("id") Long id);
}

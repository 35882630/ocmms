package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.FixedAsset;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FixedAsset entity.
 */
@Repository
@JaversSpringDataAuditable
public interface FixedAssetRepository extends JpaRepository<FixedAsset, Long>, JpaSpecificationExecutor<FixedAsset> {
    default Optional<FixedAsset> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FixedAsset> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FixedAsset> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select fixedAsset from FixedAsset fixedAsset left join fetch fixedAsset.assetStatus left join fetch fixedAsset.assetType left join fetch fixedAsset.organization left join fetch fixedAsset.focalPoint left join fetch fixedAsset.capitalizedCurrency left join fetch fixedAsset.costCenter",
        countQuery = "select count(fixedAsset) from FixedAsset fixedAsset"
    )
    Page<FixedAsset> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select fixedAsset from FixedAsset fixedAsset left join fetch fixedAsset.assetStatus left join fetch fixedAsset.assetType left join fetch fixedAsset.organization left join fetch fixedAsset.focalPoint left join fetch fixedAsset.capitalizedCurrency left join fetch fixedAsset.costCenter"
    )
    List<FixedAsset> findAllWithToOneRelationships();

    @Query(
        "select fixedAsset from FixedAsset fixedAsset left join fetch fixedAsset.assetStatus left join fetch fixedAsset.assetType left join fetch fixedAsset.organization left join fetch fixedAsset.focalPoint left join fetch fixedAsset.capitalizedCurrency left join fetch fixedAsset.costCenter where fixedAsset.id =:id"
    )
    Optional<FixedAsset> findOneWithToOneRelationships(@Param("id") Long id);
}

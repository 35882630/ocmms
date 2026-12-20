package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.FixedAssetInventory;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FixedAssetInventory entity.
 */
@Repository
@JaversSpringDataAuditable
public interface FixedAssetInventoryRepository
    extends JpaRepository<FixedAssetInventory, Long>, JpaSpecificationExecutor<FixedAssetInventory>
{
    default Optional<FixedAssetInventory> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FixedAssetInventory> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FixedAssetInventory> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select fixedAssetInventory from FixedAssetInventory fixedAssetInventory left join fetch fixedAssetInventory.coordinator left join fetch fixedAssetInventory.approvedBy",
        countQuery = "select count(fixedAssetInventory) from FixedAssetInventory fixedAssetInventory"
    )
    Page<FixedAssetInventory> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select fixedAssetInventory from FixedAssetInventory fixedAssetInventory left join fetch fixedAssetInventory.coordinator left join fetch fixedAssetInventory.approvedBy"
    )
    List<FixedAssetInventory> findAllWithToOneRelationships();

    @Query(
        "select fixedAssetInventory from FixedAssetInventory fixedAssetInventory left join fetch fixedAssetInventory.coordinator left join fetch fixedAssetInventory.approvedBy where fixedAssetInventory.id =:id"
    )
    Optional<FixedAssetInventory> findOneWithToOneRelationships(@Param("id") Long id);
}

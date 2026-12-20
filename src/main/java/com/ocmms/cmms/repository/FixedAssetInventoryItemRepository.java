package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FixedAssetInventoryItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface FixedAssetInventoryItemRepository
    extends JpaRepository<FixedAssetInventoryItem, Long>, JpaSpecificationExecutor<FixedAssetInventoryItem>
{
    default Optional<FixedAssetInventoryItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FixedAssetInventoryItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FixedAssetInventoryItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select fixedAssetInventoryItem from FixedAssetInventoryItem fixedAssetInventoryItem left join fetch fixedAssetInventoryItem.inventory left join fetch fixedAssetInventoryItem.fixedAsset left join fetch fixedAssetInventoryItem.countedBy left join fetch fixedAssetInventoryItem.rfidTag",
        countQuery = "select count(fixedAssetInventoryItem) from FixedAssetInventoryItem fixedAssetInventoryItem"
    )
    Page<FixedAssetInventoryItem> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select fixedAssetInventoryItem from FixedAssetInventoryItem fixedAssetInventoryItem left join fetch fixedAssetInventoryItem.inventory left join fetch fixedAssetInventoryItem.fixedAsset left join fetch fixedAssetInventoryItem.countedBy left join fetch fixedAssetInventoryItem.rfidTag"
    )
    List<FixedAssetInventoryItem> findAllWithToOneRelationships();

    @Query(
        "select fixedAssetInventoryItem from FixedAssetInventoryItem fixedAssetInventoryItem left join fetch fixedAssetInventoryItem.inventory left join fetch fixedAssetInventoryItem.fixedAsset left join fetch fixedAssetInventoryItem.countedBy left join fetch fixedAssetInventoryItem.rfidTag where fixedAssetInventoryItem.id =:id"
    )
    Optional<FixedAssetInventoryItem> findOneWithToOneRelationships(@Param("id") Long id);
}

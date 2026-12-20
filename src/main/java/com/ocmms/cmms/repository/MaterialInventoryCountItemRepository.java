package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialInventoryCountItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialInventoryCountItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialInventoryCountItemRepository
    extends JpaRepository<MaterialInventoryCountItem, Long>, JpaSpecificationExecutor<MaterialInventoryCountItem>
{
    default Optional<MaterialInventoryCountItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialInventoryCountItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialInventoryCountItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialInventoryCountItem from MaterialInventoryCountItem materialInventoryCountItem left join fetch materialInventoryCountItem.materialInventoryCount left join fetch materialInventoryCountItem.materialInventory left join fetch materialInventoryCountItem.countedBy left join fetch materialInventoryCountItem.confirmedBy",
        countQuery = "select count(materialInventoryCountItem) from MaterialInventoryCountItem materialInventoryCountItem"
    )
    Page<MaterialInventoryCountItem> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialInventoryCountItem from MaterialInventoryCountItem materialInventoryCountItem left join fetch materialInventoryCountItem.materialInventoryCount left join fetch materialInventoryCountItem.materialInventory left join fetch materialInventoryCountItem.countedBy left join fetch materialInventoryCountItem.confirmedBy"
    )
    List<MaterialInventoryCountItem> findAllWithToOneRelationships();

    @Query(
        "select materialInventoryCountItem from MaterialInventoryCountItem materialInventoryCountItem left join fetch materialInventoryCountItem.materialInventoryCount left join fetch materialInventoryCountItem.materialInventory left join fetch materialInventoryCountItem.countedBy left join fetch materialInventoryCountItem.confirmedBy where materialInventoryCountItem.id =:id"
    )
    Optional<MaterialInventoryCountItem> findOneWithToOneRelationships(@Param("id") Long id);
}

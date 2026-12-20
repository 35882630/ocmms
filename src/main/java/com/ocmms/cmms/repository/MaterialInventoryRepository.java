package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialInventory;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialInventory entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialInventoryRepository extends JpaRepository<MaterialInventory, Long>, JpaSpecificationExecutor<MaterialInventory> {
    default Optional<MaterialInventory> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialInventory> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialInventory> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialInventory from MaterialInventory materialInventory left join fetch materialInventory.owner left join fetch materialInventory.abcIndicator left join fetch materialInventory.unitOfMeasure left join fetch materialInventory.materialType left join fetch materialInventory.materialDiscipline left join fetch materialInventory.materialCategory left join fetch materialInventory.instockType left join fetch materialInventory.unspscCode",
        countQuery = "select count(materialInventory) from MaterialInventory materialInventory"
    )
    Page<MaterialInventory> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialInventory from MaterialInventory materialInventory left join fetch materialInventory.owner left join fetch materialInventory.abcIndicator left join fetch materialInventory.unitOfMeasure left join fetch materialInventory.materialType left join fetch materialInventory.materialDiscipline left join fetch materialInventory.materialCategory left join fetch materialInventory.instockType left join fetch materialInventory.unspscCode"
    )
    List<MaterialInventory> findAllWithToOneRelationships();

    @Query(
        "select materialInventory from MaterialInventory materialInventory left join fetch materialInventory.owner left join fetch materialInventory.abcIndicator left join fetch materialInventory.unitOfMeasure left join fetch materialInventory.materialType left join fetch materialInventory.materialDiscipline left join fetch materialInventory.materialCategory left join fetch materialInventory.instockType left join fetch materialInventory.unspscCode where materialInventory.id =:id"
    )
    Optional<MaterialInventory> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialInventoryCount;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialInventoryCount entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialInventoryCountRepository
    extends JpaRepository<MaterialInventoryCount, Long>, JpaSpecificationExecutor<MaterialInventoryCount>
{
    default Optional<MaterialInventoryCount> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialInventoryCount> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialInventoryCount> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialInventoryCount from MaterialInventoryCount materialInventoryCount left join fetch materialInventoryCount.coordinator left join fetch materialInventoryCount.approvedBy",
        countQuery = "select count(materialInventoryCount) from MaterialInventoryCount materialInventoryCount"
    )
    Page<MaterialInventoryCount> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialInventoryCount from MaterialInventoryCount materialInventoryCount left join fetch materialInventoryCount.coordinator left join fetch materialInventoryCount.approvedBy"
    )
    List<MaterialInventoryCount> findAllWithToOneRelationships();

    @Query(
        "select materialInventoryCount from MaterialInventoryCount materialInventoryCount left join fetch materialInventoryCount.coordinator left join fetch materialInventoryCount.approvedBy where materialInventoryCount.id =:id"
    )
    Optional<MaterialInventoryCount> findOneWithToOneRelationships(@Param("id") Long id);
}

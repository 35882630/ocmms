package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.RfidTag;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RfidTag entity.
 */
@Repository
@JaversSpringDataAuditable
public interface RfidTagRepository extends JpaRepository<RfidTag, Long>, JpaSpecificationExecutor<RfidTag> {
    default Optional<RfidTag> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RfidTag> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RfidTag> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select rfidTag from RfidTag rfidTag left join fetch rfidTag.equipment left join fetch rfidTag.materialInventory left join fetch rfidTag.fixedAsset left join fetch rfidTag.lastKnownFunctionalLocation left join fetch rfidTag.lastKnownWarehouse",
        countQuery = "select count(rfidTag) from RfidTag rfidTag"
    )
    Page<RfidTag> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select rfidTag from RfidTag rfidTag left join fetch rfidTag.equipment left join fetch rfidTag.materialInventory left join fetch rfidTag.fixedAsset left join fetch rfidTag.lastKnownFunctionalLocation left join fetch rfidTag.lastKnownWarehouse"
    )
    List<RfidTag> findAllWithToOneRelationships();

    @Query(
        "select rfidTag from RfidTag rfidTag left join fetch rfidTag.equipment left join fetch rfidTag.materialInventory left join fetch rfidTag.fixedAsset left join fetch rfidTag.lastKnownFunctionalLocation left join fetch rfidTag.lastKnownWarehouse where rfidTag.id =:id"
    )
    Optional<RfidTag> findOneWithToOneRelationships(@Param("id") Long id);
}

package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EquipmentType;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EquipmentType entity.
 */
@Repository
@JaversSpringDataAuditable
public interface EquipmentTypeRepository extends JpaRepository<EquipmentType, Long>, JpaSpecificationExecutor<EquipmentType> {
    default Optional<EquipmentType> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<EquipmentType> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<EquipmentType> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select equipmentType from EquipmentType equipmentType left join fetch equipmentType.parentEquipmentType",
        countQuery = "select count(equipmentType) from EquipmentType equipmentType"
    )
    Page<EquipmentType> findAllWithToOneRelationships(Pageable pageable);

    @Query("select equipmentType from EquipmentType equipmentType left join fetch equipmentType.parentEquipmentType")
    List<EquipmentType> findAllWithToOneRelationships();

    @Query(
        "select equipmentType from EquipmentType equipmentType left join fetch equipmentType.parentEquipmentType where equipmentType.id =:id"
    )
    Optional<EquipmentType> findOneWithToOneRelationships(@Param("id") Long id);
}

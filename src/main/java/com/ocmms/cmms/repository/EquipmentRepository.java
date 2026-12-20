package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.Equipment;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Equipment entity.
 */
@Repository
@JaversSpringDataAuditable
public interface EquipmentRepository extends JpaRepository<Equipment, Long>, JpaSpecificationExecutor<Equipment> {
    default Optional<Equipment> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Equipment> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Equipment> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select equipment from Equipment equipment left join fetch equipment.manufacturer left join fetch equipment.plantSection left join fetch equipment.equipmentCategory left join fetch equipment.equipmentType left join fetch equipment.plantLocation left join fetch equipment.weightUom left join fetch equipment.procurementInformation left join fetch equipment.ehssCriticalType left join fetch equipment.regulatoryType left join fetch equipment.equipmentStatus left join fetch equipment.owner left join fetch equipment.fixedAsset left join fetch equipment.materialInventory",
        countQuery = "select count(equipment) from Equipment equipment"
    )
    Page<Equipment> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select equipment from Equipment equipment left join fetch equipment.manufacturer left join fetch equipment.plantSection left join fetch equipment.equipmentCategory left join fetch equipment.equipmentType left join fetch equipment.plantLocation left join fetch equipment.weightUom left join fetch equipment.procurementInformation left join fetch equipment.ehssCriticalType left join fetch equipment.regulatoryType left join fetch equipment.equipmentStatus left join fetch equipment.owner left join fetch equipment.fixedAsset left join fetch equipment.materialInventory"
    )
    List<Equipment> findAllWithToOneRelationships();

    @Query(
        "select equipment from Equipment equipment left join fetch equipment.manufacturer left join fetch equipment.plantSection left join fetch equipment.equipmentCategory left join fetch equipment.equipmentType left join fetch equipment.plantLocation left join fetch equipment.weightUom left join fetch equipment.procurementInformation left join fetch equipment.ehssCriticalType left join fetch equipment.regulatoryType left join fetch equipment.equipmentStatus left join fetch equipment.owner left join fetch equipment.fixedAsset left join fetch equipment.materialInventory where equipment.id =:id"
    )
    Optional<Equipment> findOneWithToOneRelationships(@Param("id") Long id);
}

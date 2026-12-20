package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EquipmentMaintenancePlan;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EquipmentMaintenancePlan entity.
 */
@Repository
@JaversSpringDataAuditable
public interface EquipmentMaintenancePlanRepository extends JpaRepository<EquipmentMaintenancePlan, Long> {
    default Optional<EquipmentMaintenancePlan> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<EquipmentMaintenancePlan> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<EquipmentMaintenancePlan> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select equipmentMaintenancePlan from EquipmentMaintenancePlan equipmentMaintenancePlan left join fetch equipmentMaintenancePlan.equipment left join fetch equipmentMaintenancePlan.inspectionStandard left join fetch equipmentMaintenancePlan.maintenanceStandard left join fetch equipmentMaintenancePlan.conditionRule left join fetch equipmentMaintenancePlan.overhaulStandard left join fetch equipmentMaintenancePlan.assignedTo",
        countQuery = "select count(equipmentMaintenancePlan) from EquipmentMaintenancePlan equipmentMaintenancePlan"
    )
    Page<EquipmentMaintenancePlan> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select equipmentMaintenancePlan from EquipmentMaintenancePlan equipmentMaintenancePlan left join fetch equipmentMaintenancePlan.equipment left join fetch equipmentMaintenancePlan.inspectionStandard left join fetch equipmentMaintenancePlan.maintenanceStandard left join fetch equipmentMaintenancePlan.conditionRule left join fetch equipmentMaintenancePlan.overhaulStandard left join fetch equipmentMaintenancePlan.assignedTo"
    )
    List<EquipmentMaintenancePlan> findAllWithToOneRelationships();

    @Query(
        "select equipmentMaintenancePlan from EquipmentMaintenancePlan equipmentMaintenancePlan left join fetch equipmentMaintenancePlan.equipment left join fetch equipmentMaintenancePlan.inspectionStandard left join fetch equipmentMaintenancePlan.maintenanceStandard left join fetch equipmentMaintenancePlan.conditionRule left join fetch equipmentMaintenancePlan.overhaulStandard left join fetch equipmentMaintenancePlan.assignedTo where equipmentMaintenancePlan.id =:id"
    )
    Optional<EquipmentMaintenancePlan> findOneWithToOneRelationships(@Param("id") Long id);
}

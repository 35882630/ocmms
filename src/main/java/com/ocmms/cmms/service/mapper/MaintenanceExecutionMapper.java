package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EquipmentMaintenancePlan;
import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.EquipmentMaintenancePlanDTO;
import com.ocmms.cmms.service.dto.MaintenanceExecutionDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaintenanceExecution} and its DTO {@link MaintenanceExecutionDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaintenanceExecutionMapper extends EntityMapper<MaintenanceExecutionDTO, MaintenanceExecution> {
    @Mapping(target = "plan", source = "plan", qualifiedByName = "equipmentMaintenancePlanPlanCode")
    @Mapping(target = "executedBy", source = "executedBy", qualifiedByName = "organizationMemberFullName")
    MaintenanceExecutionDTO toDto(MaintenanceExecution s);

    @Named("equipmentMaintenancePlanPlanCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "planCode", source = "planCode")
    EquipmentMaintenancePlanDTO toDtoEquipmentMaintenancePlanPlanCode(EquipmentMaintenancePlan equipmentMaintenancePlan);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.EquipmentMaintenancePlan;
import com.ocmms.cmms.domain.InspectionStandard;
import com.ocmms.cmms.domain.MaintenanceConditionRule;
import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.OverhaulStandard;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.EquipmentMaintenancePlanDTO;
import com.ocmms.cmms.service.dto.InspectionStandardDTO;
import com.ocmms.cmms.service.dto.MaintenanceConditionRuleDTO;
import com.ocmms.cmms.service.dto.MaintenanceStandardDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.OverhaulStandardDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EquipmentMaintenancePlan} and its DTO {@link EquipmentMaintenancePlanDTO}.
 */
@Mapper(componentModel = "spring")
public interface EquipmentMaintenancePlanMapper extends EntityMapper<EquipmentMaintenancePlanDTO, EquipmentMaintenancePlan> {
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    @Mapping(target = "inspectionStandard", source = "inspectionStandard", qualifiedByName = "inspectionStandardStandardCode")
    @Mapping(target = "maintenanceStandard", source = "maintenanceStandard", qualifiedByName = "maintenanceStandardStandardCode")
    @Mapping(target = "conditionRule", source = "conditionRule", qualifiedByName = "maintenanceConditionRuleRuleCode")
    @Mapping(target = "overhaulStandard", source = "overhaulStandard", qualifiedByName = "overhaulStandardStandardCode")
    @Mapping(target = "assignedTo", source = "assignedTo", qualifiedByName = "organizationMemberFullName")
    EquipmentMaintenancePlanDTO toDto(EquipmentMaintenancePlan s);

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);

    @Named("inspectionStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    InspectionStandardDTO toDtoInspectionStandardStandardCode(InspectionStandard inspectionStandard);

    @Named("maintenanceStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    MaintenanceStandardDTO toDtoMaintenanceStandardStandardCode(MaintenanceStandard maintenanceStandard);

    @Named("maintenanceConditionRuleRuleCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "ruleCode", source = "ruleCode")
    MaintenanceConditionRuleDTO toDtoMaintenanceConditionRuleRuleCode(MaintenanceConditionRule maintenanceConditionRule);

    @Named("overhaulStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    OverhaulStandardDTO toDtoOverhaulStandardStandardCode(OverhaulStandard overhaulStandard);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

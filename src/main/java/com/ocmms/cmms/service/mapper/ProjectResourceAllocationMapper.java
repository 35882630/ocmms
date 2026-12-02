package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectResourceAllocation;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectResourceAllocation} and its DTO {@link ProjectResourceAllocationDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectResourceAllocationMapper extends EntityMapper<ProjectResourceAllocationDTO, ProjectResourceAllocation> {
    @Mapping(target = "project", source = "project", qualifiedByName = "projectProjectCode")
    @Mapping(target = "projectTask", source = "projectTask", qualifiedByName = "projectTaskTaskCode")
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberPersonnelId")
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryCode")
    ProjectResourceAllocationDTO toDto(ProjectResourceAllocation s);

    @Named("projectProjectCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "projectCode", source = "projectCode")
    ProjectDTO toDtoProjectProjectCode(Project project);

    @Named("projectTaskTaskCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "taskCode", source = "taskCode")
    ProjectTaskDTO toDtoProjectTaskTaskCode(ProjectTask projectTask);

    @Named("organizationMemberPersonnelId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "personnelId", source = "personnelId")
    OrganizationMemberDTO toDtoOrganizationMemberPersonnelId(OrganizationMember organizationMember);

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);

    @Named("materialInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    MaterialInventoryDTO toDtoMaterialInventoryCode(MaterialInventory materialInventory);
}

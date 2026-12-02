package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectCostRecord;
import com.ocmms.cmms.domain.ProjectResourceAllocation;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.service.dto.CurrencyDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProjectCostRecordDTO;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectCostRecord} and its DTO {@link ProjectCostRecordDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectCostRecordMapper extends EntityMapper<ProjectCostRecordDTO, ProjectCostRecord> {
    @Mapping(target = "project", source = "project", qualifiedByName = "projectProjectCode")
    @Mapping(target = "projectTask", source = "projectTask", qualifiedByName = "projectTaskTaskCode")
    @Mapping(target = "resourceAllocation", source = "resourceAllocation", qualifiedByName = "projectResourceAllocationAllocationCode")
    @Mapping(target = "currency", source = "currency", qualifiedByName = "currencyCode")
    @Mapping(target = "approvedBy", source = "approvedBy", qualifiedByName = "organizationMemberFullName")
    ProjectCostRecordDTO toDto(ProjectCostRecord s);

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

    @Named("projectResourceAllocationAllocationCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "allocationCode", source = "allocationCode")
    ProjectResourceAllocationDTO toDtoProjectResourceAllocationAllocationCode(ProjectResourceAllocation projectResourceAllocation);

    @Named("currencyCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    CurrencyDTO toDtoCurrencyCode(Currency currency);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

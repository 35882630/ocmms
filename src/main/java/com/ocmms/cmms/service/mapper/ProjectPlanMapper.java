package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectPlan;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.dto.ProjectPlanDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectPlan} and its DTO {@link ProjectPlanDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectPlanMapper extends EntityMapper<ProjectPlanDTO, ProjectPlan> {
    @Mapping(target = "project", source = "project", qualifiedByName = "projectProjectCode")
    @Mapping(target = "approvedBy", source = "approvedBy", qualifiedByName = "organizationMemberFullName")
    ProjectPlanDTO toDto(ProjectPlan s);

    @Named("projectProjectCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "projectCode", source = "projectCode")
    ProjectDTO toDtoProjectProjectCode(Project project);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

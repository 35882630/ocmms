package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectPlan;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.dto.ProjectPlanDTO;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectTask} and its DTO {@link ProjectTaskDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectTaskMapper extends EntityMapper<ProjectTaskDTO, ProjectTask> {
    @Mapping(target = "project", source = "project", qualifiedByName = "projectProjectCode")
    @Mapping(target = "plan", source = "plan", qualifiedByName = "projectPlanPlanCode")
    @Mapping(target = "parent", source = "parent", qualifiedByName = "projectTaskWbsCode")
    @Mapping(target = "assignee", source = "assignee", qualifiedByName = "organizationMemberFullName")
    ProjectTaskDTO toDto(ProjectTask s);

    @Named("projectProjectCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "projectCode", source = "projectCode")
    ProjectDTO toDtoProjectProjectCode(Project project);

    @Named("projectPlanPlanCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "planCode", source = "planCode")
    ProjectPlanDTO toDtoProjectPlanPlanCode(ProjectPlan projectPlan);

    @Named("projectTaskWbsCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "wbsCode", source = "wbsCode")
    ProjectTaskDTO toDtoProjectTaskWbsCode(ProjectTask projectTask);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectSummary;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProjectDTO;
import com.ocmms.cmms.service.dto.ProjectSummaryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectSummary} and its DTO {@link ProjectSummaryDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectSummaryMapper extends EntityMapper<ProjectSummaryDTO, ProjectSummary> {
    @Mapping(target = "project", source = "project", qualifiedByName = "projectProjectCode")
    @Mapping(target = "reportedBy", source = "reportedBy", qualifiedByName = "organizationMemberFullName")
    ProjectSummaryDTO toDto(ProjectSummary s);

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

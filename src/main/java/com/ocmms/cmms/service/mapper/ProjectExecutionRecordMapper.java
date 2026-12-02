package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProjectExecutionRecord;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProjectExecutionRecordDTO;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectExecutionRecord} and its DTO {@link ProjectExecutionRecordDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectExecutionRecordMapper extends EntityMapper<ProjectExecutionRecordDTO, ProjectExecutionRecord> {
    @Mapping(target = "projectTask", source = "projectTask", qualifiedByName = "projectTaskTaskCode")
    @Mapping(target = "recordedBy", source = "recordedBy", qualifiedByName = "organizationMemberFullName")
    ProjectExecutionRecordDTO toDto(ProjectExecutionRecord s);

    @Named("projectTaskTaskCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "taskCode", source = "taskCode")
    ProjectTaskDTO toDtoProjectTaskTaskCode(ProjectTask projectTask);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

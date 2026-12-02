package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcessAlarmChangeLog;
import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProcessAlarmChangeLogDTO;
import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProcessAlarmChangeLog} and its DTO {@link ProcessAlarmChangeLogDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProcessAlarmChangeLogMapper extends EntityMapper<ProcessAlarmChangeLogDTO, ProcessAlarmChangeLog> {
    @Mapping(target = "releasedBy", source = "releasedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "reviewedBy", source = "reviewedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "developedBy", source = "developedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "processAlarmDefinition", source = "processAlarmDefinition", qualifiedByName = "processAlarmDefinitionDescription")
    ProcessAlarmChangeLogDTO toDto(ProcessAlarmChangeLog s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("processAlarmDefinitionDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    ProcessAlarmDefinitionDTO toDtoProcessAlarmDefinitionDescription(ProcessAlarmDefinition processAlarmDefinition);
}

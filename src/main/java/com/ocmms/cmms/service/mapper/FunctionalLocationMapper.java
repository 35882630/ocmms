package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FunctionalLocation} and its DTO {@link FunctionalLocationDTO}.
 */
@Mapper(componentModel = "spring")
public interface FunctionalLocationMapper extends EntityMapper<FunctionalLocationDTO, FunctionalLocation> {
    @Mapping(target = "abcIndicator", source = "abcIndicator", qualifiedByName = "abcIndicatorIndicator")
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationOrgName")
    @Mapping(target = "plantSection", source = "plantSection", qualifiedByName = "plantSectionDescription")
    @Mapping(target = "plantLocation", source = "plantLocation", qualifiedByName = "plantLocationDescription")
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "parentLocation", source = "parentLocation", qualifiedByName = "functionalLocationTag")
    @Mapping(target = "workTasks", source = "workTasks", qualifiedByName = "workTaskIdSet")
    FunctionalLocationDTO toDto(FunctionalLocation s);

    @Mapping(target = "workTasks", ignore = true)
    @Mapping(target = "removeWorkTask", ignore = true)
    FunctionalLocation toEntity(FunctionalLocationDTO functionalLocationDTO);

    @Named("abcIndicatorIndicator")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "indicator", source = "indicator")
    AbcIndicatorDTO toDtoAbcIndicatorIndicator(AbcIndicator abcIndicator);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);

    @Named("plantSectionDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    PlantSectionDTO toDtoPlantSectionDescription(PlantSection plantSection);

    @Named("plantLocationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    PlantLocationDTO toDtoPlantLocationDescription(PlantLocation plantLocation);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);

    @Named("workTaskId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkTaskDTO toDtoWorkTaskId(WorkTask workTask);

    @Named("workTaskIdSet")
    default Set<WorkTaskDTO> toDtoWorkTaskIdSet(Set<WorkTask> workTask) {
        return workTask.stream().map(this::toDtoWorkTaskId).collect(Collectors.toSet());
    }
}

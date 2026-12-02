package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.WorkHourSummary;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.dto.WorkHourSummaryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkHourSummary} and its DTO {@link WorkHourSummaryDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkHourSummaryMapper extends EntityMapper<WorkHourSummaryDTO, WorkHourSummary> {
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberPersonnelId")
    @Mapping(target = "plantSection", source = "plantSection", qualifiedByName = "plantSectionCode")
    WorkHourSummaryDTO toDto(WorkHourSummary s);

    @Named("organizationMemberPersonnelId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "personnelId", source = "personnelId")
    OrganizationMemberDTO toDtoOrganizationMemberPersonnelId(OrganizationMember organizationMember);

    @Named("plantSectionCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PlantSectionDTO toDtoPlantSectionCode(PlantSection plantSection);
}

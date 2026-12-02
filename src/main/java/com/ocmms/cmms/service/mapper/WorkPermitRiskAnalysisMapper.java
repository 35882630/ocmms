package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.WorkPermitRiskAnalysis;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitRiskAnalysisDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkPermitRiskAnalysis} and its DTO {@link WorkPermitRiskAnalysisDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkPermitRiskAnalysisMapper extends EntityMapper<WorkPermitRiskAnalysisDTO, WorkPermitRiskAnalysis> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    @Mapping(target = "assessedBy", source = "assessedBy", qualifiedByName = "organizationMemberFullName")
    WorkPermitRiskAnalysisDTO toDto(WorkPermitRiskAnalysis s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

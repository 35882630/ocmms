package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.WorkPermitApproval;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.WorkPermitApprovalDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkPermitApproval} and its DTO {@link WorkPermitApprovalDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkPermitApprovalMapper extends EntityMapper<WorkPermitApprovalDTO, WorkPermitApproval> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    @Mapping(target = "reviewer", source = "reviewer", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "actionBy", source = "actionBy", qualifiedByName = "organizationMemberFullName")
    WorkPermitApprovalDTO toDto(WorkPermitApproval s);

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

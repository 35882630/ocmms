package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PpeType;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.WorkPermitPpe;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.PpeTypeDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitPpeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkPermitPpe} and its DTO {@link WorkPermitPpeDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkPermitPpeMapper extends EntityMapper<WorkPermitPpeDTO, WorkPermitPpe> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    @Mapping(target = "ppeType", source = "ppeType", qualifiedByName = "ppeTypePpeCode")
    @Mapping(target = "verifiedBy", source = "verifiedBy", qualifiedByName = "organizationMemberFullName")
    WorkPermitPpeDTO toDto(WorkPermitPpe s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);

    @Named("ppeTypePpeCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "ppeCode", source = "ppeCode")
    PpeTypeDTO toDtoPpeTypePpeCode(PpeType ppeType);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

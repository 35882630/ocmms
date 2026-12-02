package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.OvertimeRegister;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.OvertimeRegisterDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OvertimeRegister} and its DTO {@link OvertimeRegisterDTO}.
 */
@Mapper(componentModel = "spring")
public interface OvertimeRegisterMapper extends EntityMapper<OvertimeRegisterDTO, OvertimeRegister> {
    @Mapping(target = "requester", source = "requester", qualifiedByName = "organizationMemberId")
    @Mapping(target = "approvedBy", source = "approvedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "confirmedBy", source = "confirmedBy", qualifiedByName = "organizationMemberFullName")
    OvertimeRegisterDTO toDto(OvertimeRegister s);

    @Named("organizationMemberId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OrganizationMemberDTO toDtoOrganizationMemberId(OrganizationMember organizationMember);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ShortMessageDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ShortMessage} and its DTO {@link ShortMessageDTO}.
 */
@Mapper(componentModel = "spring")
public interface ShortMessageMapper extends EntityMapper<ShortMessageDTO, ShortMessage> {
    @Mapping(target = "submitter", source = "submitter", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "approver", source = "approver", qualifiedByName = "organizationMemberFullName")
    ShortMessageDTO toDto(ShortMessage s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

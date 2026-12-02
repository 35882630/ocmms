package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.User;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OrganizationMember} and its DTO {@link OrganizationMemberDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrganizationMemberMapper extends EntityMapper<OrganizationMemberDTO, OrganizationMember> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationDescription")
    OrganizationMemberDTO toDto(OrganizationMember s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("organizationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    OrganizationDTO toDtoOrganizationDescription(Organization organization);
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Organization} and its DTO {@link OrganizationDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrganizationMapper extends EntityMapper<OrganizationDTO, Organization> {
    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationOrgName")
    OrganizationDTO toDto(Organization s);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);
}

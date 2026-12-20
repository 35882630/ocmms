package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import java.util.HashSet;
import java.util.Set;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Organization} and its DTO {@link OrganizationDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrganizationMapper extends EntityMapper<OrganizationDTO, Organization> {
    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationOrgName")
    @Mapping(target = "childOrganizations", source = "childOrganizations", qualifiedByName = "organizationChildSummaries")
    OrganizationDTO toDto(Organization s);

    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationParentEntity")
    @Mapping(target = "childOrganizations", ignore = true)
    Organization toEntity(OrganizationDTO dto);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);

    @Named("organizationParentEntity")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    Organization organizationToParentEntity(OrganizationDTO dto);

    @Named("organizationChildSummaries")
    default Set<OrganizationDTO> organizationChildSummaries(Set<Organization> children) {
        Set<OrganizationDTO> summaries = new HashSet<>();
        if (children == null) {
            return summaries;
        }
        for (Organization child : children) {
            OrganizationDTO summary = new OrganizationDTO();
            summary.setId(child.getId());
            summary.setCode(child.getCode());
            summary.setOrgName(child.getOrgName());
            summaries.add(summary);
        }
        return summaries;
    }

    default void updateEntity(OrganizationDTO dto, Organization entity) {
        entity.setCode(dto.getCode());
        entity.setOrgName(dto.getOrgName());
        entity.setAddress(dto.getAddress());
        entity.setPhone(dto.getPhone());
        entity.setMail(dto.getMail());
        entity.setIsSubOrg(dto.getIsSubOrg());
        entity.setDisabled(dto.getDisabled());
        entity.setOrganizationLevel(dto.getOrganizationLevel());
        entity.setOrganizationType(dto.getOrganizationType());
        entity.setRoot(dto.getRoot());
        entity.setParentOrganization(null);
    }
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Organization} and its DTO {@link OrganizationDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrganizationMapper extends EntityMapper<OrganizationDTO, Organization> {
    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationOrgName")
    @Mapping(target = "childOrganizations", source = "childOrganizationses", qualifiedByName = "organizationChildSummaries")
    OrganizationDTO toDto(Organization s);

    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationReference")
    @Mapping(target = "childOrganizationses", ignore = true)
    @Mapping(target = "childOrganizations", ignore = true)
    Organization toEntity(OrganizationDTO dto);

    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationReference")
    @Mapping(target = "childOrganizationses", ignore = true)
    @Mapping(target = "childOrganizations", ignore = true)
    void partialUpdate(@MappingTarget Organization entity, OrganizationDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parentOrganization", source = "parentOrganization", qualifiedByName = "organizationReference")
    @Mapping(target = "childOrganizationses", ignore = true)
    @Mapping(target = "childOrganizations", ignore = true)
    void updateEntity(OrganizationDTO dto, @MappingTarget Organization entity);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);

    @Named("organizationReference")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    Organization toEntityOrganizationReference(OrganizationDTO organization);

    @Named("organizationChildSummaries")
    default Set<OrganizationDTO> toDtoOrganizationChildSummaries(Set<Organization> children) {
        if (children == null || children.isEmpty()) {
            return new LinkedHashSet<>();
        }
        return children.stream().map(this::toDtoOrganizationChildSummary).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    @Named("organizationChildSummary")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    OrganizationDTO toDtoOrganizationChildSummary(Organization organization);
}

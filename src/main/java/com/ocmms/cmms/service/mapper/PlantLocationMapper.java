package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PlantLocation} and its DTO {@link PlantLocationDTO}.
 */
@Mapper(componentModel = "spring")
public interface PlantLocationMapper extends EntityMapper<PlantLocationDTO, PlantLocation> {
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationOrgName")
    PlantLocationDTO toDto(PlantLocation s);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);
}

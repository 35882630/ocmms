package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PlantSection} and its DTO {@link PlantSectionDTO}.
 */
@Mapper(componentModel = "spring")
public interface PlantSectionMapper extends EntityMapper<PlantSectionDTO, PlantSection> {
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationDescription")
    PlantSectionDTO toDto(PlantSection s);

    @Named("organizationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    OrganizationDTO toDtoOrganizationDescription(Organization organization);
}

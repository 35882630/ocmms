package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.CostCenter;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.service.dto.CostCenterDTO;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CostCenter} and its DTO {@link CostCenterDTO}.
 */
@Mapper(componentModel = "spring")
public interface CostCenterMapper extends EntityMapper<CostCenterDTO, CostCenter> {
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationDescription")
    CostCenterDTO toDto(CostCenter s);

    @Named("organizationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    OrganizationDTO toDtoOrganizationDescription(Organization organization);
}

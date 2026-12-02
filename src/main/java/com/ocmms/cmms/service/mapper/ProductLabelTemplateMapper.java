package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProductLabelTemplate;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProductLabelTemplate} and its DTO {@link ProductLabelTemplateDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductLabelTemplateMapper extends EntityMapper<ProductLabelTemplateDTO, ProductLabelTemplate> {
    @Mapping(target = "developedBy", source = "developedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "approvedBy", source = "approvedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationDescription")
    ProductLabelTemplateDTO toDto(ProductLabelTemplate s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("organizationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    OrganizationDTO toDtoOrganizationDescription(Organization organization);
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.domain.ProductLabelTemplate;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProcessOrder} and its DTO {@link ProcessOrderDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProcessOrderMapper extends EntityMapper<ProcessOrderDTO, ProcessOrder> {
    @Mapping(target = "unitOfMeasure", source = "unitOfMeasure", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "organizationOrgName")
    @Mapping(target = "productLabelTemplate", source = "productLabelTemplate", qualifiedByName = "productLabelTemplateCode")
    ProcessOrderDTO toDto(ProcessOrder s);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);

    @Named("productLabelTemplateCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    ProductLabelTemplateDTO toDtoProductLabelTemplateCode(ProductLabelTemplate productLabelTemplate);
}

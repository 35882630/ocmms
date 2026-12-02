package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.PurchaseRequestCategory;
import com.ocmms.cmms.domain.PurchaseRequestPriority;
import com.ocmms.cmms.service.dto.CurrencyDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProcurementInformation} and its DTO {@link ProcurementInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProcurementInformationMapper extends EntityMapper<ProcurementInformationDTO, ProcurementInformation> {
    @Mapping(target = "requester", source = "requester", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryCode")
    @Mapping(target = "currency", source = "currency", qualifiedByName = "currencyCode")
    @Mapping(target = "purchaseRequestPriority", source = "purchaseRequestPriority", qualifiedByName = "purchaseRequestPriorityCode")
    @Mapping(target = "purchaseRequestCategory", source = "purchaseRequestCategory", qualifiedByName = "purchaseRequestCategoryCode")
    @Mapping(target = "supplier", source = "supplier", qualifiedByName = "organizationDescription")
    ProcurementInformationDTO toDto(ProcurementInformation s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("materialInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    MaterialInventoryDTO toDtoMaterialInventoryCode(MaterialInventory materialInventory);

    @Named("currencyCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    CurrencyDTO toDtoCurrencyCode(Currency currency);

    @Named("purchaseRequestPriorityCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PurchaseRequestPriorityDTO toDtoPurchaseRequestPriorityCode(PurchaseRequestPriority purchaseRequestPriority);

    @Named("purchaseRequestCategoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PurchaseRequestCategoryDTO toDtoPurchaseRequestCategoryCode(PurchaseRequestCategory purchaseRequestCategory);

    @Named("organizationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    OrganizationDTO toDtoOrganizationDescription(Organization organization);
}

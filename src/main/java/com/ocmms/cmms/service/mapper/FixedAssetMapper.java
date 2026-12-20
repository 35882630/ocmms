package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AssetStatus;
import com.ocmms.cmms.domain.AssetType;
import com.ocmms.cmms.domain.CostCenter;
import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.AssetStatusDTO;
import com.ocmms.cmms.service.dto.AssetTypeDTO;
import com.ocmms.cmms.service.dto.CostCenterDTO;
import com.ocmms.cmms.service.dto.CurrencyDTO;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FixedAsset} and its DTO {@link FixedAssetDTO}.
 */
@Mapper(componentModel = "spring")
public interface FixedAssetMapper extends EntityMapper<FixedAssetDTO, FixedAsset> {
    @Mapping(target = "assetStatus", source = "assetStatus", qualifiedByName = "assetStatusDescription")
    @Mapping(target = "assetType", source = "assetType", qualifiedByName = "assetTypeDescription")
    @Mapping(target = "organization", source = "organization", qualifiedByName = "organizationOrgName")
    @Mapping(target = "focalPoint", source = "focalPoint", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "capitalizedCurrency", source = "capitalizedCurrency", qualifiedByName = "currencyCode")
    @Mapping(target = "costCenter", source = "costCenter", qualifiedByName = "costCenterDescription")
    FixedAssetDTO toDto(FixedAsset s);

    @Named("assetStatusDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    AssetStatusDTO toDtoAssetStatusDescription(AssetStatus assetStatus);

    @Named("assetTypeDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    AssetTypeDTO toDtoAssetTypeDescription(AssetType assetType);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("currencyCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    CurrencyDTO toDtoCurrencyCode(Currency currency);

    @Named("costCenterDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    CostCenterDTO toDtoCostCenterDescription(CostCenter costCenter);
}

package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
import com.ocmms.cmms.service.dto.FixedAssetInventoryItemDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.RfidTagDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FixedAssetInventoryItem} and its DTO {@link FixedAssetInventoryItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface FixedAssetInventoryItemMapper extends EntityMapper<FixedAssetInventoryItemDTO, FixedAssetInventoryItem> {
    @Mapping(target = "inventory", source = "inventory", qualifiedByName = "fixedAssetInventoryInventoryCode")
    @Mapping(target = "fixedAsset", source = "fixedAsset", qualifiedByName = "fixedAssetAssetCode")
    @Mapping(target = "countedBy", source = "countedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "rfidTag", source = "rfidTag", qualifiedByName = "rfidTagTagUid")
    FixedAssetInventoryItemDTO toDto(FixedAssetInventoryItem s);

    @Named("fixedAssetInventoryInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "inventoryCode", source = "inventoryCode")
    FixedAssetInventoryDTO toDtoFixedAssetInventoryInventoryCode(FixedAssetInventory fixedAssetInventory);

    @Named("fixedAssetAssetCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "assetCode", source = "assetCode")
    FixedAssetDTO toDtoFixedAssetAssetCode(FixedAsset fixedAsset);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("rfidTagTagUid")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tagUid", source = "tagUid")
    RfidTagDTO toDtoRfidTagTagUid(RfidTag rfidTag);
}

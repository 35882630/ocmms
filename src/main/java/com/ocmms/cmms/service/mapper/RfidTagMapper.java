package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.RfidTagDTO;
import com.ocmms.cmms.service.dto.WarehouseDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RfidTag} and its DTO {@link RfidTagDTO}.
 */
@Mapper(componentModel = "spring")
public interface RfidTagMapper extends EntityMapper<RfidTagDTO, RfidTag> {
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryCode")
    @Mapping(target = "fixedAsset", source = "fixedAsset", qualifiedByName = "fixedAssetAssetCode")
    @Mapping(target = "lastKnownFunctionalLocation", source = "lastKnownFunctionalLocation", qualifiedByName = "functionalLocationTag")
    @Mapping(target = "lastKnownWarehouse", source = "lastKnownWarehouse", qualifiedByName = "warehouseCode")
    RfidTagDTO toDto(RfidTag s);

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);

    @Named("materialInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    MaterialInventoryDTO toDtoMaterialInventoryCode(MaterialInventory materialInventory);

    @Named("fixedAssetAssetCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "assetCode", source = "assetCode")
    FixedAssetDTO toDtoFixedAssetAssetCode(FixedAsset fixedAsset);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);

    @Named("warehouseCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    WarehouseDTO toDtoWarehouseCode(Warehouse warehouse);
}

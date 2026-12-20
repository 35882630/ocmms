package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialInventoryCount;
import com.ocmms.cmms.domain.MaterialInventoryCountItem;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryCountItemDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialInventoryCountItem} and its DTO {@link MaterialInventoryCountItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialInventoryCountItemMapper extends EntityMapper<MaterialInventoryCountItemDTO, MaterialInventoryCountItem> {
    @Mapping(target = "materialInventoryCount", source = "materialInventoryCount", qualifiedByName = "materialInventoryCountInventoryCode")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryCode")
    @Mapping(target = "countedBy", source = "countedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "confirmedBy", source = "confirmedBy", qualifiedByName = "organizationMemberFullName")
    MaterialInventoryCountItemDTO toDto(MaterialInventoryCountItem s);

    @Named("materialInventoryCountInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "inventoryCode", source = "inventoryCode")
    MaterialInventoryCountDTO toDtoMaterialInventoryCountInventoryCode(MaterialInventoryCount materialInventoryCount);

    @Named("materialInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    MaterialInventoryDTO toDtoMaterialInventoryCode(MaterialInventory materialInventory);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

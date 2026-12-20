package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FixedAssetInventory} and its DTO {@link FixedAssetInventoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface FixedAssetInventoryMapper extends EntityMapper<FixedAssetInventoryDTO, FixedAssetInventory> {
    @Mapping(target = "coordinator", source = "coordinator", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "approvedBy", source = "approvedBy", qualifiedByName = "organizationMemberFullName")
    FixedAssetInventoryDTO toDto(FixedAssetInventory s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}

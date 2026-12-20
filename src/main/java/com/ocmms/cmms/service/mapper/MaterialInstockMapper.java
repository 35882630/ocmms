package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialInstock;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.service.dto.MaterialInstockDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.dto.StockLocationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialInstock} and its DTO {@link MaterialInstockDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialInstockMapper extends EntityMapper<MaterialInstockDTO, MaterialInstock> {
    @Mapping(target = "receiver", source = "receiver", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "procurementInformation", source = "procurementInformation", qualifiedByName = "procurementInformationId")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryId")
    @Mapping(target = "stockLocation", source = "stockLocation", qualifiedByName = "stockLocationCode")
    MaterialInstockDTO toDto(MaterialInstock s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("procurementInformationId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProcurementInformationDTO toDtoProcurementInformationId(ProcurementInformation procurementInformation);

    @Named("materialInventoryId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MaterialInventoryDTO toDtoMaterialInventoryId(MaterialInventory materialInventory);

    @Named("stockLocationCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    StockLocationDTO toDtoStockLocationCode(StockLocation stockLocation);
}

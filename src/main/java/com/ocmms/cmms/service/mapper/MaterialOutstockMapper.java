package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialInstock;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialOutstock;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.service.dto.MaterialInstockDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.MaterialOutstockDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialOutstock} and its DTO {@link MaterialOutstockDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialOutstockMapper extends EntityMapper<MaterialOutstockDTO, MaterialOutstock> {
    @Mapping(target = "receiver", source = "receiver", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "keeper", source = "keeper", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "workTask", source = "workTask", qualifiedByName = "workTaskDescription")
    @Mapping(target = "materialInstock", source = "materialInstock", qualifiedByName = "materialInstockId")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryId")
    @Mapping(target = "procurementInformation", source = "procurementInformation", qualifiedByName = "procurementInformationId")
    MaterialOutstockDTO toDto(MaterialOutstock s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("workTaskDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    WorkTaskDTO toDtoWorkTaskDescription(WorkTask workTask);

    @Named("materialInstockId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MaterialInstockDTO toDtoMaterialInstockId(MaterialInstock materialInstock);

    @Named("materialInventoryId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MaterialInventoryDTO toDtoMaterialInventoryId(MaterialInventory materialInventory);

    @Named("procurementInformationId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProcurementInformationDTO toDtoProcurementInformationId(ProcurementInformation procurementInformation);
}

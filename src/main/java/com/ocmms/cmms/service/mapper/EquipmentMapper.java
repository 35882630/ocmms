package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.EquipmentCategory;
import com.ocmms.cmms.domain.EquipmentStatus;
import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Equipment} and its DTO {@link EquipmentDTO}.
 */
@Mapper(componentModel = "spring")
public interface EquipmentMapper extends EntityMapper<EquipmentDTO, Equipment> {
    @Mapping(target = "manufacturer", source = "manufacturer", qualifiedByName = "organizationOrgName")
    @Mapping(target = "plantSection", source = "plantSection", qualifiedByName = "plantSectionCode")
    @Mapping(target = "equipmentCategory", source = "equipmentCategory", qualifiedByName = "equipmentCategoryCode")
    @Mapping(target = "equipmentType", source = "equipmentType", qualifiedByName = "equipmentTypeCode")
    @Mapping(target = "plantLocation", source = "plantLocation", qualifiedByName = "plantLocationCode")
    @Mapping(target = "weightUom", source = "weightUom", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "procurementInformation", source = "procurementInformation", qualifiedByName = "procurementInformationPurchaseOrder")
    @Mapping(target = "ehssCriticalType", source = "ehssCriticalType", qualifiedByName = "ehssCriticalTypeCode")
    @Mapping(target = "regulatoryType", source = "regulatoryType", qualifiedByName = "regulatoryTypeCode")
    @Mapping(target = "equipmentStatus", source = "equipmentStatus", qualifiedByName = "equipmentStatusCode")
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "fixedAsset", source = "fixedAsset", qualifiedByName = "fixedAssetAssetCode")
    @Mapping(target = "materialInventory", source = "materialInventory", qualifiedByName = "materialInventoryCode")
    @Mapping(target = "workTasks", source = "workTasks", qualifiedByName = "workTaskIdSet")
    EquipmentDTO toDto(Equipment s);

    @Mapping(target = "workTasks", ignore = true)
    @Mapping(target = "removeWorkTask", ignore = true)
    Equipment toEntity(EquipmentDTO equipmentDTO);

    @Named("organizationOrgName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "orgName", source = "orgName")
    OrganizationDTO toDtoOrganizationOrgName(Organization organization);

    @Named("plantSectionCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PlantSectionDTO toDtoPlantSectionCode(PlantSection plantSection);

    @Named("equipmentCategoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    EquipmentCategoryDTO toDtoEquipmentCategoryCode(EquipmentCategory equipmentCategory);

    @Named("equipmentTypeCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    EquipmentTypeDTO toDtoEquipmentTypeCode(EquipmentType equipmentType);

    @Named("plantLocationCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PlantLocationDTO toDtoPlantLocationCode(PlantLocation plantLocation);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);

    @Named("procurementInformationPurchaseOrder")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "purchaseOrder", source = "purchaseOrder")
    ProcurementInformationDTO toDtoProcurementInformationPurchaseOrder(ProcurementInformation procurementInformation);

    @Named("ehssCriticalTypeCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    EhssCriticalTypeDTO toDtoEhssCriticalTypeCode(EhssCriticalType ehssCriticalType);

    @Named("regulatoryTypeCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    RegulatoryTypeDTO toDtoRegulatoryTypeCode(RegulatoryType regulatoryType);

    @Named("equipmentStatusCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    EquipmentStatusDTO toDtoEquipmentStatusCode(EquipmentStatus equipmentStatus);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("fixedAssetAssetCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "assetCode", source = "assetCode")
    FixedAssetDTO toDtoFixedAssetAssetCode(FixedAsset fixedAsset);

    @Named("materialInventoryCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    MaterialInventoryDTO toDtoMaterialInventoryCode(MaterialInventory materialInventory);

    @Named("workTaskId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkTaskDTO toDtoWorkTaskId(WorkTask workTask);

    @Named("workTaskIdSet")
    default Set<WorkTaskDTO> toDtoWorkTaskIdSet(Set<WorkTask> workTask) {
        return workTask.stream().map(this::toDtoWorkTaskId).collect(Collectors.toSet());
    }
}

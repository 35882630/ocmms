package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.InspectionStandardItem;
import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.domain.MaintenanceExecutionItem;
import com.ocmms.cmms.domain.MaintenanceStandardItem;
import com.ocmms.cmms.domain.OverhaulStandardStep;
import com.ocmms.cmms.service.dto.InspectionStandardItemDTO;
import com.ocmms.cmms.service.dto.MaintenanceExecutionDTO;
import com.ocmms.cmms.service.dto.MaintenanceExecutionItemDTO;
import com.ocmms.cmms.service.dto.MaintenanceStandardItemDTO;
import com.ocmms.cmms.service.dto.OverhaulStandardStepDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaintenanceExecutionItem} and its DTO {@link MaintenanceExecutionItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaintenanceExecutionItemMapper extends EntityMapper<MaintenanceExecutionItemDTO, MaintenanceExecutionItem> {
    @Mapping(target = "execution", source = "execution", qualifiedByName = "maintenanceExecutionExecutionCode")
    @Mapping(target = "inspectionStandardItem", source = "inspectionStandardItem", qualifiedByName = "inspectionStandardItemItemCode")
    @Mapping(target = "maintenanceStandardItem", source = "maintenanceStandardItem", qualifiedByName = "maintenanceStandardItemItemCode")
    @Mapping(target = "overhaulStandardStep", source = "overhaulStandardStep", qualifiedByName = "overhaulStandardStepStepCode")
    MaintenanceExecutionItemDTO toDto(MaintenanceExecutionItem s);

    @Named("maintenanceExecutionExecutionCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "executionCode", source = "executionCode")
    MaintenanceExecutionDTO toDtoMaintenanceExecutionExecutionCode(MaintenanceExecution maintenanceExecution);

    @Named("inspectionStandardItemItemCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "itemCode", source = "itemCode")
    InspectionStandardItemDTO toDtoInspectionStandardItemItemCode(InspectionStandardItem inspectionStandardItem);

    @Named("maintenanceStandardItemItemCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "itemCode", source = "itemCode")
    MaintenanceStandardItemDTO toDtoMaintenanceStandardItemItemCode(MaintenanceStandardItem maintenanceStandardItem);

    @Named("overhaulStandardStepStepCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "stepCode", source = "stepCode")
    OverhaulStandardStepDTO toDtoOverhaulStandardStepStepCode(OverhaulStandardStep overhaulStandardStep);
}

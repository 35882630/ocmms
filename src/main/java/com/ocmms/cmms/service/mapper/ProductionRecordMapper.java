package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.domain.ProductionRecord;
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.service.dto.ProductionRecordDTO;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProductionRecord} and its DTO {@link ProductionRecordDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductionRecordMapper extends EntityMapper<ProductionRecordDTO, ProductionRecord> {
    @Mapping(
        target = "productionShiftSchedule",
        source = "productionShiftSchedule",
        qualifiedByName = "productionShiftScheduleScheduleCode"
    )
    @Mapping(target = "plantSection", source = "plantSection", qualifiedByName = "plantSectionCode")
    @Mapping(target = "unit", source = "unit", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "processOrder", source = "processOrder", qualifiedByName = "processOrderProcessOrder")
    ProductionRecordDTO toDto(ProductionRecord s);

    @Named("productionShiftScheduleScheduleCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "scheduleCode", source = "scheduleCode")
    ProductionShiftScheduleDTO toDtoProductionShiftScheduleScheduleCode(ProductionShiftSchedule productionShiftSchedule);

    @Named("plantSectionCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PlantSectionDTO toDtoPlantSectionCode(PlantSection plantSection);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);

    @Named("processOrderProcessOrder")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "processOrder", source = "processOrder")
    ProcessOrderDTO toDtoProcessOrderProcessOrder(ProcessOrder processOrder);
}

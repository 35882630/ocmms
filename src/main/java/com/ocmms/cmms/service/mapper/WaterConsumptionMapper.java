package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.domain.WaterConsumption;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import com.ocmms.cmms.service.dto.WaterConsumptionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WaterConsumption} and its DTO {@link WaterConsumptionDTO}.
 */
@Mapper(componentModel = "spring")
public interface WaterConsumptionMapper extends EntityMapper<WaterConsumptionDTO, WaterConsumption> {
    @Mapping(target = "meter", source = "meter", qualifiedByName = "utilityMeterMeterCode")
    @Mapping(target = "unit", source = "unit", qualifiedByName = "unitOfMeasureMeasurement")
    WaterConsumptionDTO toDto(WaterConsumption s);

    @Named("utilityMeterMeterCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "meterCode", source = "meterCode")
    UtilityMeterDTO toDtoUtilityMeterMeterCode(UtilityMeter utilityMeter);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);
}

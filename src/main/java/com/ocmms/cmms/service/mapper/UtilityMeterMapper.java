package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UtilityMeter} and its DTO {@link UtilityMeterDTO}.
 */
@Mapper(componentModel = "spring")
public interface UtilityMeterMapper extends EntityMapper<UtilityMeterDTO, UtilityMeter> {
    @Mapping(target = "unit", source = "unit", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "plantSection", source = "plantSection", qualifiedByName = "plantSectionCode")
    @Mapping(target = "functionalLocation", source = "functionalLocation", qualifiedByName = "functionalLocationTag")
    UtilityMeterDTO toDto(UtilityMeter s);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);

    @Named("plantSectionCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    PlantSectionDTO toDtoPlantSectionCode(PlantSection plantSection);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);
}

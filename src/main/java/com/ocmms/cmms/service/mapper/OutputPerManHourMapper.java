package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.OutputPerManHour;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.OutputPerManHourDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OutputPerManHour} and its DTO {@link OutputPerManHourDTO}.
 */
@Mapper(componentModel = "spring")
public interface OutputPerManHourMapper extends EntityMapper<OutputPerManHourDTO, OutputPerManHour> {
    @Mapping(target = "uom", source = "uom", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "dashboardSubTopic", source = "dashboardSubTopic", qualifiedByName = "dashboardSubTopicSubTopic")
    OutputPerManHourDTO toDto(OutputPerManHour s);

    @Named("unitOfMeasureMeasurement")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "measurement", source = "measurement")
    UnitOfMeasureDTO toDtoUnitOfMeasureMeasurement(UnitOfMeasure unitOfMeasure);

    @Named("dashboardSubTopicSubTopic")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "subTopic", source = "subTopic")
    DashboardSubTopicDTO toDtoDashboardSubTopicSubTopic(DashboardSubTopic dashboardSubTopic);
}

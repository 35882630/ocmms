package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.EffectiveCapability;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.EffectiveCapabilityDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EffectiveCapability} and its DTO {@link EffectiveCapabilityDTO}.
 */
@Mapper(componentModel = "spring")
public interface EffectiveCapabilityMapper extends EntityMapper<EffectiveCapabilityDTO, EffectiveCapability> {
    @Mapping(target = "uom", source = "uom", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "dashboardSubTopic", source = "dashboardSubTopic", qualifiedByName = "dashboardSubTopicSubTopic")
    EffectiveCapabilityDTO toDto(EffectiveCapability s);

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

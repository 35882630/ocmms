package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.QualityIssue;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.QualityIssueDTO;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link QualityIssue} and its DTO {@link QualityIssueDTO}.
 */
@Mapper(componentModel = "spring")
public interface QualityIssueMapper extends EntityMapper<QualityIssueDTO, QualityIssue> {
    @Mapping(target = "uom", source = "uom", qualifiedByName = "unitOfMeasureMeasurement")
    @Mapping(target = "dashboardSubTopic", source = "dashboardSubTopic", qualifiedByName = "dashboardSubTopicSubTopic")
    QualityIssueDTO toDto(QualityIssue s);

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

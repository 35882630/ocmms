package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.service.ObservationHazardousQueryService;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria.IncidentSeverityFilter;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.ZonedDateTimeFilter;

@Service
public class IncidentsTriangleService implements SubTopicDataService {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentsTriangleService.class);

    private final ObservationHazardousQueryService observationHazardousQueryService;

    public IncidentsTriangleService(ObservationHazardousQueryService observationHazardousQueryService) {
        this.observationHazardousQueryService = observationHazardousQueryService;
    }

    public Long countBySeverityAndObservationDateTimeBetween(
        IncidentSeverity severity,
        ZonedDateTime observationDateTimeAfter,
        ZonedDateTime observationDateTimeBefore
    ) {
        IncidentSeverityFilter severityFilter = new IncidentSeverityFilter();
        severityFilter.setEquals(severity);
        ZonedDateTimeFilter observationDateTimeFilter = new ZonedDateTimeFilter();
        observationDateTimeFilter.setGreaterThanOrEqual(observationDateTimeAfter);
        observationDateTimeFilter.setLessThanOrEqual(observationDateTimeBefore);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setSeverity(severityFilter);
        criteria.setObservationDateTime(observationDateTimeFilter);
        return observationHazardousQueryService.countByCriteria(criteria);
    }

    public Long countBySeverity(IncidentSeverity severity) {
        IncidentSeverityFilter severityFilter = new IncidentSeverityFilter();
        severityFilter.setEquals(severity);
        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setSeverity(severityFilter);
        return observationHazardousQueryService.countByCriteria(criteria);
    }

    public Long countBySeverityAndHighPotentialIsTrueAndObservationDateTimeBetween(
        IncidentSeverity severity,
        ZonedDateTime observationDateTimeAfter,
        ZonedDateTime observationDateTimeBefore
    ) {
        IncidentSeverityFilter severityFilter = new IncidentSeverityFilter();
        severityFilter.setEquals(severity);

        ZonedDateTimeFilter observationDateTimeFilter = new ZonedDateTimeFilter();
        observationDateTimeFilter.setGreaterThanOrEqual(observationDateTimeAfter);
        observationDateTimeFilter.setLessThanOrEqual(observationDateTimeBefore);

        BooleanFilter highPotentialFilter = new BooleanFilter();
        highPotentialFilter.setEquals(true);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setSeverity(severityFilter);
        criteria.setObservationDateTime(observationDateTimeFilter);
        criteria.setHighPotential(highPotentialFilter);
        return observationHazardousQueryService.countByCriteria(criteria);
    }

    public Long countBySeverityAndHighPotentialIsTrue(IncidentSeverity severity) {
        IncidentSeverityFilter severityFilter = new IncidentSeverityFilter();
        severityFilter.setEquals(severity);

        BooleanFilter highPotentialFilter = new BooleanFilter();
        highPotentialFilter.setEquals(true);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setSeverity(severityFilter);
        criteria.setHighPotential(highPotentialFilter);

        return observationHazardousQueryService.countByCriteria(criteria);
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        LocalDateTime localStart = LocalDateTime.now().withDayOfYear(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
        LOG.info(localStart.toString());
        ZonedDateTime start = localStart.atZone(ZoneId.systemDefault());
        LOG.info(start.toString());
        LocalDateTime localEnd = LocalDateTime.now();
        LOG.info(localEnd.toString());
        ZonedDateTime end = localEnd.atZone(ZoneId.systemDefault());
        LOG.info(end.toString());
        List<String> category = Arrays.stream(IncidentSeverity.values()).map(Enum::name).toList();
        for (String incidentClass : category) {
            if (dashboardSubTopic.getLegend().equals("YTD")) {
                subTopicData.getCategory().add(incidentClass);
                subTopicData
                    .getValues()
                    .add(
                        BigDecimal.valueOf(
                            countBySeverityAndObservationDateTimeBetween(IncidentSeverity.valueOf(incidentClass), start, end)
                        )
                    );
            } else if (dashboardSubTopic.getLegend().equals("TOTAL")) {
                subTopicData.getCategory().add(incidentClass);
                subTopicData.getValues().add(BigDecimal.valueOf(countBySeverity(IncidentSeverity.valueOf(incidentClass))));
            } else if (dashboardSubTopic.getLegend().equals("YTDHIPO")) {
                subTopicData.getCategory().add(incidentClass);
                subTopicData
                    .getValues()
                    .add(
                        BigDecimal.valueOf(
                            countBySeverityAndHighPotentialIsTrueAndObservationDateTimeBetween(
                                IncidentSeverity.valueOf(incidentClass),
                                start,
                                end
                            )
                        )
                    );
            } else if (dashboardSubTopic.getLegend().equals("TOTALHIPO")) {
                subTopicData.getCategory().add(incidentClass);
                subTopicData
                    .getValues()
                    .add(BigDecimal.valueOf(countBySeverityAndHighPotentialIsTrue(IncidentSeverity.valueOf(incidentClass))));
            }
        }
        return subTopicData;
    }
}

package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.repository.customer.ObservationHazardousCustomerRepository;
import com.ocmms.cmms.service.ObservationHazardousQueryService;
import com.ocmms.cmms.service.OrganizationMemberQueryService;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria.IncidentSeverityFilter;
import com.ocmms.cmms.service.criteria.OrganizationMemberCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.ZonedDateTimeFilter;

@Service
public class IncidentsPerformanceService implements SubTopicDataService {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentsPerformanceService.class);
    private final ObservationHazardousQueryService observationHazardousQueryService;
    private final ObservationHazardousCustomerRepository observationHazardousCustomerRepository;
    private final OrganizationMemberQueryService organizationMemberQueryService;

    public IncidentsPerformanceService(
        ObservationHazardousQueryService observationHazardousQueryService,
        ObservationHazardousCustomerRepository observationHazardousCustomerRepository,
        OrganizationMemberQueryService organizationMemberQueryService
    ) {
        this.observationHazardousQueryService = observationHazardousQueryService;
        this.observationHazardousCustomerRepository = observationHazardousCustomerRepository;
        this.organizationMemberQueryService = organizationMemberQueryService;
    }

    public long getHeadCount(int year) {
        ZonedDateTimeFilter enrollmentDateFilter = new ZonedDateTimeFilter();
        enrollmentDateFilter.setLessThanOrEqual(getStartTime(year));

        ZonedDateTimeFilter resignationDateFilter = new ZonedDateTimeFilter();
        resignationDateFilter.setGreaterThanOrEqual(getEndTime(year));

        OrganizationMemberCriteria criteria = new OrganizationMemberCriteria();
        criteria.setEnrollmentDate(enrollmentDateFilter);
        criteria.setResignationDate(resignationDateFilter);

        return organizationMemberQueryService.countByCriteria(criteria);
    }

    public long getObservationHazardousCount(int year) {
        ZonedDateTimeFilter observationDateTimeFilter = new ZonedDateTimeFilter();
        observationDateTimeFilter.setLessThanOrEqual(getEndTime(year));
        observationDateTimeFilter.setGreaterThanOrEqual(getStartTime(year));

        IncidentSeverityFilter incidentSeverityFilter = new IncidentSeverityFilter();
        incidentSeverityFilter.setEquals(IncidentSeverity.E);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setObservationDateTime(observationDateTimeFilter);
        criteria.setSeverity(incidentSeverityFilter);

        return observationHazardousQueryService.countByCriteria(criteria);
    }

    public long getObservationHazardousOntimeClosureCount(int year) {
        ZonedDateTimeFilter plannedCompletionTimeFilter = new ZonedDateTimeFilter();
        plannedCompletionTimeFilter.setLessThanOrEqual(getEndTime(year));
        plannedCompletionTimeFilter.setGreaterThanOrEqual(getStartTime(year));

        IncidentSeverityFilter incidentSeverityFilter = new IncidentSeverityFilter();
        incidentSeverityFilter.setEquals(IncidentSeverity.E);

        BooleanFilter overDueFilter = new BooleanFilter();
        overDueFilter.setNotEquals(true);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setPlannedCompletionTime(plannedCompletionTimeFilter);
        criteria.setSeverity(incidentSeverityFilter);
        criteria.setOverDue(overDueFilter);

        return observationHazardousQueryService.countByCriteria(criteria);
    }

    public long getObservationHazardousPlanCompletionCount(int year) {
        ZonedDateTimeFilter plannedCompletionTimeFilter = new ZonedDateTimeFilter();
        plannedCompletionTimeFilter.setLessThanOrEqual(getEndTime(year));
        plannedCompletionTimeFilter.setGreaterThanOrEqual(getStartTime(year));

        IncidentSeverityFilter incidentSeverityFilter = new IncidentSeverityFilter();
        incidentSeverityFilter.setEquals(IncidentSeverity.E);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        criteria.setPlannedCompletionTime(plannedCompletionTimeFilter);
        criteria.setSeverity(incidentSeverityFilter);

        return observationHazardousQueryService.countByCriteria(criteria);
    }

    public long getObservationHazardousParticipationCount(int year) {
        return observationHazardousCustomerRepository.countRaiseObservationHazardousPersonnel(
            getStartTime(year),
            getEndTime(year),
            IncidentSeverity.E
        );
    }

    public ZonedDateTime getStartTime(int year) {
        return ZonedDateTime.of(year, 1, 1, 0, 0, 0, 0, ZoneId.systemDefault());
    }

    public ZonedDateTime getEndTime(int year) {
        if (ZonedDateTime.now().getYear() == year) {
            return ZonedDateTime.now();
        } else {
            return ZonedDateTime.of(year, 12, 31, 23, 59, 59, 999_999_999, ZoneId.systemDefault());
        }
    }

    public BigDecimal getParticipationRate(int year) {
        long totalPersonnel = getHeadCount(year);
        long participationPersonnel = getObservationHazardousParticipationCount(year);
        return BigDecimal.valueOf(participationPersonnel * 100).divide(BigDecimal.valueOf(totalPersonnel), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getPerCapita(int year) {
        long totalPersonnel = getHeadCount(year);
        long totalConcern = getObservationHazardousCount(year);
        return BigDecimal.valueOf(totalConcern).divide(BigDecimal.valueOf(totalPersonnel), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getOnTimeClosureRate(int year) {
        long totalPlan = getObservationHazardousPlanCompletionCount(year);
        long totalCompletion = getObservationHazardousOntimeClosureCount(year);
        return BigDecimal.valueOf(totalCompletion * 100).divide(BigDecimal.valueOf(totalPlan), 2, RoundingMode.HALF_UP);
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        Integer counter = dashboardSubTopic.getPeriodCount();
        int year = ZonedDateTime.now().getYear() - counter + 1;
        for (int i = 0; i < counter; i++) {
            if (dashboardSubTopic.getSubTopic().equals("PR")) {
                subTopicData.getCategory().add(getCategory(year));
                subTopicData.getValues().add(getParticipationRate(year));
            } else if (dashboardSubTopic.getSubTopic().equals("TOTAL")) {
                subTopicData.getCategory().add(getCategory(year));
                subTopicData.getValues().add(BigDecimal.valueOf(getObservationHazardousCount(year)));
            } else if (dashboardSubTopic.getSubTopic().equals("PC")) {
                subTopicData.getCategory().add(getCategory(year));
                subTopicData.getValues().add(getPerCapita(year));
            } else if (dashboardSubTopic.getSubTopic().equals("OTCR")) {
                subTopicData.getCategory().add(getCategory(year));
                subTopicData.getValues().add(getOnTimeClosureRate(year));
            }
            year = year + 1;
        }
        return subTopicData;
    }

    private String getCategory(int year) {
        String category = "";
        if (ZonedDateTime.now().getYear() == year) {
            category = String.valueOf(year) + "YTD";
        } else {
            category = String.valueOf(year);
        }
        return category;
    }
}

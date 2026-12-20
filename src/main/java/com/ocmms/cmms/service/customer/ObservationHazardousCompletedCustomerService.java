package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.ObservationStatus;
import com.ocmms.cmms.service.ObservationHazardousQueryService;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria.ObservationStatusFilter;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ObservationHazardousCompletedCustomerService implements SubTopicDataService {

    private final ObservationHazardousQueryService observationHazardousQueryService;

    public ObservationHazardousCompletedCustomerService(ObservationHazardousQueryService observationHazardousQueryService) {
        this.observationHazardousQueryService = observationHazardousQueryService;
    }

    @Override
    public SubTopicData<List<ObservationHazardousDTO>> getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData<List<ObservationHazardousDTO>> subTopicData = new SubTopicData<>();
        //ZonedDateTime start = ZonedDateTime.now().minusDays(dashboardSubTopic.getPeriodCount());

        //ZonedDateTimeFilter actualCompletionTimeFilter = new ZonedDateTimeFilter();
        //actualCompletionTimeFilter.setGreaterThanOrEqual(start);

        ObservationStatusFilter observationStatusFilter = new ObservationStatusFilter();
        observationStatusFilter.setEquals(ObservationStatus.CLOSED);

        ObservationHazardousCriteria criteria = new ObservationHazardousCriteria();
        //criteria.setActualCompletionTime(actualCompletionTimeFilter);
        criteria.setStatus(observationStatusFilter);

        Sort sort = Sort.by(Sort.Direction.DESC, "actualCompletionTime");

        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount(), sort);

        List<ObservationHazardousDTO> observationHazardous = observationHazardousQueryService.findByCriteria(criteria, page).getContent();

        subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
        subTopicData.getValues().add(observationHazardous);
        return subTopicData;
    }
}

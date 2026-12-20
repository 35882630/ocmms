package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.SafetyDayType;
import com.ocmms.cmms.service.SafetyOperationDayQueryService;
import com.ocmms.cmms.service.criteria.SafetyOperationDayCriteria;
import com.ocmms.cmms.service.criteria.SafetyOperationDayCriteria.SafetyDayTypeFilter;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SafetyOperationDayCustomerService implements SubTopicDataService {

    private final SafetyOperationDayQueryService safetyOperationDayQueryService;

    public SafetyOperationDayCustomerService(SafetyOperationDayQueryService safetyOperationDayQueryService) {
        this.safetyOperationDayQueryService = safetyOperationDayQueryService;
    }

    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        if (dashboardSubTopic.getSubTopic() != null && dashboardSubTopic.getSubTopic().equals(SafetyDayType.CURRENT.name())) {
            subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
            subTopicData.getValues().add(BigDecimal.valueOf(getSafetyOperationDays(SafetyDayType.CURRENT)));
        } else {
            subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());
            subTopicData.getValues().add(BigDecimal.valueOf(getSafetyOperationDays(SafetyDayType.HISTORICAL)));
        }
        return subTopicData;
    }

    private Long getSafetyOperationDays(SafetyDayType safetyDayType) {
        Long days = 0L;
        SafetyDayTypeFilter safetyDayTypeFilter = new SafetyDayTypeFilter();
        safetyDayTypeFilter.setEquals(safetyDayType);

        Pageable page = PageRequest.of(0, 1);

        SafetyOperationDayCriteria safetyOperationDayCriteria = new SafetyOperationDayCriteria();
        safetyOperationDayCriteria.setSafetyDayType(safetyDayTypeFilter);

        List<SafetyOperationDayDTO> safetyOperationDayDTOS = safetyOperationDayQueryService
            .findByCriteria(safetyOperationDayCriteria, page)
            .getContent();

        SafetyOperationDayDTO safetyOperationDay = safetyOperationDayDTOS.getFirst();

        if (safetyDayType.equals(SafetyDayType.CURRENT)) {
            ZonedDateTime startDay = safetyOperationDay.getStartDay();
            ZonedDateTime now = ZonedDateTime.now();
            days = ChronoUnit.DAYS.between(startDay, now);
        } else {
            days = Long.valueOf(safetyOperationDay.getDays());
        }
        return days;
    }
}

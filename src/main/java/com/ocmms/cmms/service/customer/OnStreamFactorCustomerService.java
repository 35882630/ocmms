package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.PeriodType;
import com.ocmms.cmms.service.OnStreamFactorQueryService;
import com.ocmms.cmms.service.criteria.OnStreamFactorCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.OnStreamFactorDTO;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.LongFilter;

@Service
public class OnStreamFactorCustomerService implements SubTopicDataService {

    private final OnStreamFactorQueryService onStreamFactorQueryService;

    public OnStreamFactorCustomerService(OnStreamFactorQueryService onStreamFactorQueryService) {
        this.onStreamFactorQueryService = onStreamFactorQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        OnStreamFactorCriteria criteria = new OnStreamFactorCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(dashboardSubTopic.getId());
        criteria.setDashboardSubTopicId(longFilter);
        Sort sort = Sort.by(Direction.ASC, "dataRecordTime");
        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount(), sort);
        List<OnStreamFactorDTO> onStreamFactorDTOS = onStreamFactorQueryService.findByCriteria(criteria, page).getContent();
        for (OnStreamFactorDTO onStreamFactorDTO : onStreamFactorDTOS) {
            subTopicData.getCategory().add(getCategory(dashboardSubTopic, onStreamFactorDTO));
            subTopicData.getValues().add(onStreamFactorDTO.getResultValue());
        }
        return subTopicData;
    }

    private String getCategory(DashboardSubTopicDTO dashboardSubTopic, OnStreamFactorDTO onStreamFactorDTO) {
        String category = "";

        if (dashboardSubTopic.getPeriodType().equals(PeriodType.LATEST)) {
            category = dashboardSubTopic.getSubTopic(); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.DAY)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM-d", Locale.US);
            category = onStreamFactorDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MONTH)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM, yyyy", Locale.US);
            category = onStreamFactorDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.YEAR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("yyyy", Locale.US);
            category = onStreamFactorDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"

            if (
                onStreamFactorDTO.getDataRecordTime().getYear() == LocalDate.now().getYear() &&
                LocalDate.now().isBefore(LocalDate.of(LocalDate.now().getYear(), 12, 30))
            ) {
                category = category + "YTD";
            }
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.HOUR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = onStreamFactorDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MINUTE)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = onStreamFactorDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.QUARTER)) {
            int month = onStreamFactorDTO.getDataRecordTime().getMonthValue(); // 1~12
            int year = onStreamFactorDTO.getDataRecordTime().getYear(); // 1~12
            int quarter = (month - 1) / 3 + 1; // 1~4
            category = year + "Q" + quarter;
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.SECOND)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.US);
            category = onStreamFactorDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.WEEK)) {
            int year = onStreamFactorDTO.getDataRecordTime().getYear();
            int weekNumber = onStreamFactorDTO.getDataRecordTime().get(WeekFields.ISO.weekOfYear());
            category = year + "W" + weekNumber;
        }
        return category;
    }
}

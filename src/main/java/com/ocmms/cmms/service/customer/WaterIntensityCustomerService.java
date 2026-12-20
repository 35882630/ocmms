package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.PeriodType;
import com.ocmms.cmms.service.WaterIntensityQueryService;
import com.ocmms.cmms.service.criteria.WaterIntensityCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.WaterIntensityDTO;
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
public class WaterIntensityCustomerService implements SubTopicDataService {

    private final WaterIntensityQueryService waterIntensityQueryService;

    public WaterIntensityCustomerService(WaterIntensityQueryService waterIntensityQueryService) {
        this.waterIntensityQueryService = waterIntensityQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        WaterIntensityCriteria criteria = new WaterIntensityCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(dashboardSubTopic.getId());
        criteria.setDashboardSubTopicId(longFilter);
        Sort sort = Sort.by(Direction.ASC, "dataRecordTime");
        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount(), sort);
        List<WaterIntensityDTO> waterIntensityDTOS = waterIntensityQueryService.findByCriteria(criteria, page).getContent();
        for (WaterIntensityDTO waterIntensityDTO : waterIntensityDTOS) {
            subTopicData.getCategory().add(getCategory(dashboardSubTopic, waterIntensityDTO));
            subTopicData.getValues().add(waterIntensityDTO.getResultValue());
        }
        return subTopicData;
    }

    private String getCategory(DashboardSubTopicDTO dashboardSubTopic, WaterIntensityDTO waterIntensityDTO) {
        String category = "";

        if (dashboardSubTopic.getPeriodType().equals(PeriodType.LATEST)) {
            category = dashboardSubTopic.getSubTopic(); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.DAY)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM-d", Locale.US);
            category = waterIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MONTH)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM, yyyy", Locale.US);
            category = waterIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.YEAR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("yyyy", Locale.US);
            category = waterIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"

            if (
                waterIntensityDTO.getDataRecordTime().getYear() == LocalDate.now().getYear() &&
                LocalDate.now().isBefore(LocalDate.of(LocalDate.now().getYear(), 12, 30))
            ) {
                category = category + "YTD";
            }
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.HOUR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = waterIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MINUTE)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = waterIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.QUARTER)) {
            int month = waterIntensityDTO.getDataRecordTime().getMonthValue(); // 1~12
            int year = waterIntensityDTO.getDataRecordTime().getYear(); // 1~12
            int quarter = (month - 1) / 3 + 1; // 1~4
            category = year + "Q" + quarter;
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.SECOND)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.US);
            category = waterIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.WEEK)) {
            int year = waterIntensityDTO.getDataRecordTime().getYear();
            int weekNumber = waterIntensityDTO.getDataRecordTime().get(WeekFields.ISO.weekOfYear());
            category = year + "W" + weekNumber;
        }
        return category;
    }
}

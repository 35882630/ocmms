package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.PeriodType;
import com.ocmms.cmms.service.ElectricityIntensityQueryService;
import com.ocmms.cmms.service.criteria.ElectricityIntensityCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.ElectricityIntensityDTO;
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
public class ElectricityIntensityCustomerService implements SubTopicDataService {

    private final ElectricityIntensityQueryService electricityIntensityQueryService;

    public ElectricityIntensityCustomerService(ElectricityIntensityQueryService electricityIntensityQueryService) {
        this.electricityIntensityQueryService = electricityIntensityQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        ElectricityIntensityCriteria criteria = new ElectricityIntensityCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(dashboardSubTopic.getId());
        criteria.setDashboardSubTopicId(longFilter);
        Sort sort = Sort.by(Direction.ASC, "dataRecordTime");
        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount(), sort);
        List<ElectricityIntensityDTO> electricityIntensityDTOS = electricityIntensityQueryService
            .findByCriteria(criteria, page)
            .getContent();
        for (ElectricityIntensityDTO electricityIntensityDTO : electricityIntensityDTOS) {
            subTopicData.getCategory().add(getCategory(dashboardSubTopic, electricityIntensityDTO));
            subTopicData.getValues().add(electricityIntensityDTO.getResultValue());
        }
        return subTopicData;
    }

    private String getCategory(DashboardSubTopicDTO dashboardSubTopic, ElectricityIntensityDTO electricityIntensityDTO) {
        String category = "";

        if (dashboardSubTopic.getPeriodType().equals(PeriodType.LATEST)) {
            category = dashboardSubTopic.getSubTopic(); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.DAY)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM-d", Locale.US);
            category = electricityIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MONTH)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM, yyyy", Locale.US);
            category = electricityIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.YEAR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("yyyy", Locale.US);
            category = electricityIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"

            if (
                electricityIntensityDTO.getDataRecordTime().getYear() == LocalDate.now().getYear() &&
                LocalDate.now().isBefore(LocalDate.of(LocalDate.now().getYear(), 12, 30))
            ) {
                category = category + "YTD";
            }
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.HOUR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = electricityIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MINUTE)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = electricityIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.QUARTER)) {
            int month = electricityIntensityDTO.getDataRecordTime().getMonthValue(); // 1~12
            int year = electricityIntensityDTO.getDataRecordTime().getYear(); // 1~12
            int quarter = (month - 1) / 3 + 1; // 1~4
            category = year + "Q" + quarter;
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.SECOND)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.US);
            category = electricityIntensityDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.WEEK)) {
            int year = electricityIntensityDTO.getDataRecordTime().getYear();
            int weekNumber = electricityIntensityDTO.getDataRecordTime().get(WeekFields.ISO.weekOfYear());
            category = year + "W" + weekNumber;
        }
        return category;
    }
}

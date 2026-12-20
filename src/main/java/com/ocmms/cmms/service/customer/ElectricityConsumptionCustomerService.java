package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.PeriodType;
import com.ocmms.cmms.service.ElectricityConsumptionQueryService;
import com.ocmms.cmms.service.criteria.ElectricityConsumptionCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.ElectricityConsumptionDTO;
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
public class ElectricityConsumptionCustomerService implements SubTopicDataService {

    private final ElectricityConsumptionQueryService electricityConsumptionQueryService;

    public ElectricityConsumptionCustomerService(ElectricityConsumptionQueryService electricityConsumptionQueryService) {
        this.electricityConsumptionQueryService = electricityConsumptionQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();

        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(dashboardSubTopic.getId());

        ElectricityConsumptionCriteria criteria = new ElectricityConsumptionCriteria();
        criteria.setDashboardSubTopicId(longFilter);

        Sort sort = Sort.by(Direction.DESC, "dataRecordTime");
        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount(), sort);
        List<ElectricityConsumptionDTO> electricityConsumptionDTOS = electricityConsumptionQueryService
            .findByCriteria(criteria, page)
            .getContent();
        //electricityConsumptionDTOS.sort(Comparator.comparing(ElectricityConsumptionDTO::getDataRecordTime));
        for (ElectricityConsumptionDTO electricityConsumptionDTO : electricityConsumptionDTOS) {
            subTopicData.getCategory().add(getCategory(dashboardSubTopic, electricityConsumptionDTO));
            subTopicData.getValues().add(electricityConsumptionDTO.getResultValue());
        }
        subTopicData.setCategory(subTopicData.getCategory().reversed());
        subTopicData.setValues(subTopicData.getValues().reversed());
        return subTopicData;
    }

    private String getCategory(DashboardSubTopicDTO dashboardSubTopic, ElectricityConsumptionDTO electricityConsumptionDTO) {
        String category = "";

        if (dashboardSubTopic.getPeriodType().equals(PeriodType.LATEST)) {
            category = dashboardSubTopic.getSubTopic(); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.DAY)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM-d", Locale.US);
            category = electricityConsumptionDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MONTH)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM, yyyy", Locale.US);
            category = electricityConsumptionDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.YEAR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("yyyy", Locale.US);
            category = electricityConsumptionDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"

            if (
                electricityConsumptionDTO.getDataRecordTime().getYear() == LocalDate.now().getYear() &&
                LocalDate.now().isBefore(LocalDate.of(LocalDate.now().getYear(), 12, 30))
            ) {
                category = category + "YTD";
            }
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.HOUR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = electricityConsumptionDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MINUTE)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = electricityConsumptionDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.QUARTER)) {
            int month = electricityConsumptionDTO.getDataRecordTime().getMonthValue(); // 1~12
            int year = electricityConsumptionDTO.getDataRecordTime().getYear(); // 1~12
            int quarter = (month - 1) / 3 + 1; // 1~4
            category = year + "Q" + quarter;
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.SECOND)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.US);
            category = electricityConsumptionDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.WEEK)) {
            int year = electricityConsumptionDTO.getDataRecordTime().getYear();
            int weekNumber = electricityConsumptionDTO.getDataRecordTime().get(WeekFields.ISO.weekOfYear());
            category = year + "W" + weekNumber;
        }
        return category;
    }
}

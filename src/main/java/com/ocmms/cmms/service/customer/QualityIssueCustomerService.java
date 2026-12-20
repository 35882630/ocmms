package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.PeriodType;
import com.ocmms.cmms.service.QualityIssueQueryService;
import com.ocmms.cmms.service.criteria.QualityIssueCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.dto.QualityIssueDTO;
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
public class QualityIssueCustomerService implements SubTopicDataService {

    private final QualityIssueQueryService qualityIssueQueryService;

    public QualityIssueCustomerService(QualityIssueQueryService qualityIssueQueryService) {
        this.qualityIssueQueryService = qualityIssueQueryService;
    }

    @Override
    public SubTopicData getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData subTopicData = new SubTopicData();
        QualityIssueCriteria criteria = new QualityIssueCriteria();
        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(dashboardSubTopic.getId());
        criteria.setDashboardSubTopicId(longFilter);
        Sort sort = Sort.by(Direction.ASC, "dataRecordTime");
        Pageable page = PageRequest.of(0, dashboardSubTopic.getPeriodCount(), sort);
        List<QualityIssueDTO> qualityIssueDTOS = qualityIssueQueryService.findByCriteria(criteria, page).getContent();
        for (QualityIssueDTO qualityIssueDTO : qualityIssueDTOS) {
            subTopicData.getCategory().add(getCategory(dashboardSubTopic, qualityIssueDTO));
            subTopicData.getValues().add(qualityIssueDTO.getResultValue());
        }
        return subTopicData;
    }

    private String getCategory(DashboardSubTopicDTO dashboardSubTopic, QualityIssueDTO qualityIssueDTO) {
        String category = "";

        if (dashboardSubTopic.getPeriodType().equals(PeriodType.LATEST)) {
            category = dashboardSubTopic.getSubTopic(); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.DAY)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM-d", Locale.US);
            category = qualityIssueDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MONTH)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("MMM, yyyy", Locale.US);
            category = qualityIssueDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.YEAR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("yyyy", Locale.US);
            category = qualityIssueDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"

            if (
                qualityIssueDTO.getDataRecordTime().getYear() == LocalDate.now().getYear() &&
                LocalDate.now().isBefore(LocalDate.of(LocalDate.now().getYear(), 12, 30))
            ) {
                category = category + "YTD";
            }
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.HOUR)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = qualityIssueDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.MINUTE)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            category = qualityIssueDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.QUARTER)) {
            int month = qualityIssueDTO.getDataRecordTime().getMonthValue(); // 1~12
            int year = qualityIssueDTO.getDataRecordTime().getYear(); // 1~12
            int quarter = (month - 1) / 3 + 1; // 1~4
            category = year + "Q" + quarter;
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.SECOND)) {
            DateTimeFormatter shortFormatter = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.US);
            category = qualityIssueDTO.getDataRecordTime().format(shortFormatter); // "Jul 18"
        }
        if (dashboardSubTopic.getPeriodType().equals(PeriodType.WEEK)) {
            int year = qualityIssueDTO.getDataRecordTime().getYear();
            int weekNumber = qualityIssueDTO.getDataRecordTime().get(WeekFields.ISO.weekOfYear());
            category = year + "W" + weekNumber;
        }
        return category;
    }
}

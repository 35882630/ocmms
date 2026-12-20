package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.DashboardTopicQueryService;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import java.util.List;
import org.quartz.JobDataMap;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import tech.jhipster.service.filter.BooleanFilter;

@Component
public class JobInitRunner implements CommandLineRunner {

    private final QuartzJobManager quartzJobManager;
    private final DashboardTopicQueryService dashboardTopicQueryService; // 你的数据库操作 Service

    public JobInitRunner(QuartzJobManager quartzJobManager, DashboardTopicQueryService dashboardTopicQueryService) {
        this.quartzJobManager = quartzJobManager;
        this.dashboardTopicQueryService = dashboardTopicQueryService;
    }

    @Override
    public void run(String... args) throws Exception {
        BooleanFilter booleanFilter = new BooleanFilter();
        booleanFilter.setEquals(true);

        DashboardTopicCriteria criteria = new DashboardTopicCriteria();
        criteria.setEnabled(booleanFilter);

        Pageable page = PageRequest.of(0, 100);

        List<DashboardTopicDTO> dashboardTopicDTOS = dashboardTopicQueryService.findByCriteria(criteria, page).getContent();

        for (DashboardTopicDTO dashboardTopicDTO : dashboardTopicDTOS) {
            boolean exists = quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD");
            JobDataMap jobDataMap = new JobDataMap();
            jobDataMap.put("topic", dashboardTopicDTO.getTopic().name());
            if (!exists) {
                quartzJobManager.addJob(
                    dashboardTopicDTO.getTopic().name(),
                    "DASHBOARD",
                    dashboardTopicDTO.getCronExpression(),
                    DynamicJob.class,
                    jobDataMap
                );
            } else {
                quartzJobManager.updateJobCron(dashboardTopicDTO.getTopic().name(), "DASHBOARD", dashboardTopicDTO.getCronExpression());
            }
        }
    }
}

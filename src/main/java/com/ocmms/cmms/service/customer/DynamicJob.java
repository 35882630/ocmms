package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.domain.enumeration.Topic;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@DisallowConcurrentExecution
public class DynamicJob implements Job {

    private static final Logger LOG = LoggerFactory.getLogger(DynamicJob.class);

    private final DashboardDataService dashboardDataService;

    public DynamicJob(DashboardDataService dashboardDataService) {
        this.dashboardDataService = dashboardDataService;
    }

    @Override
    public void execute(JobExecutionContext context) {
        JobDataMap map = context.getMergedJobDataMap();
        String topic = map.getString("topic");
        if (topic != null && !topic.isEmpty()) {
            dashboardDataService.updateDashboardTopic(Topic.valueOf(topic));
        }
    }
}

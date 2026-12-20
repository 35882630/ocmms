package com.ocmms.cmms.web.rest.customer;

import com.ocmms.cmms.service.DashboardTopicQueryService;
import com.ocmms.cmms.service.DashboardTopicService;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria;
import com.ocmms.cmms.service.customer.DynamicJob;
import com.ocmms.cmms.service.customer.QuartzJobManager;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import java.util.List;
import org.quartz.JobDataMap;
import org.quartz.SchedulerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.service.filter.BooleanFilter;

@RestController
@RequestMapping("/api/job")
public class QuartzJobController {

    private static final Logger LOG = LoggerFactory.getLogger(QuartzJobController.class);
    private final QuartzJobManager quartzJobManager;
    private final DashboardTopicQueryService dashboardTopicQueryService; // 你的数据库操作 Service
    private final DashboardTopicService dashboardTopicService; // 你的数据库操作 Service

    public QuartzJobController(
        QuartzJobManager quartzJobManager,
        DashboardTopicQueryService dashboardTopicQueryService,
        DashboardTopicService dashboardTopicService
    ) {
        this.quartzJobManager = quartzJobManager;
        this.dashboardTopicQueryService = dashboardTopicQueryService;
        this.dashboardTopicService = dashboardTopicService;
    }

    @PostMapping("/init")
    public ResponseEntity<?> init() throws SchedulerException {
        BooleanFilter booleanFilter = new BooleanFilter();
        booleanFilter.setEquals(true);

        DashboardTopicCriteria criteria = new DashboardTopicCriteria();
        criteria.setEnabled(booleanFilter);

        List<DashboardTopicDTO> dashboardTopicDTOS = dashboardTopicQueryService.findByCriteria(criteria, Pageable.unpaged()).getContent();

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
        return ResponseEntity.ok("success");
    }

    @PostMapping("/addJob/{id}")
    public ResponseEntity<?> addJob(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO != null) {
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
        return ResponseEntity.ok("add Job success");
    }

    @PostMapping("/resumeJob/{id}")
    public ResponseEntity<?> resumeJob(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO == null) {
            return ResponseEntity.notFound().build();
        }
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
            quartzJobManager.resumeJob(dashboardTopicDTO.getTopic().name(), "DASHBOARD");
        }
        return ResponseEntity.ok("resume Job success");
    }

    @PostMapping("/pauseJob/{id}")
    public ResponseEntity<?> pauseJob(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO == null || !quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD")) {
            return ResponseEntity.notFound().build();
        }
        quartzJobManager.pauseJob(dashboardTopicDTO.getTopic().name(), "DASHBOARD");
        return ResponseEntity.ok("pause Job success");
    }

    @PostMapping("/deleteJob/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO != null) {
            boolean exists = quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD");

            if (exists) {
                quartzJobManager.deleteJob(dashboardTopicDTO.getTopic().name(), "DASHBOARD");
            }
        }
        return ResponseEntity.ok("delete Job success");
    }

    @PostMapping("/triggerJob/{id}")
    public ResponseEntity<?> triggerJob(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO != null) {
            boolean exists = quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD");

            if (exists) {
                quartzJobManager.triggerJob(dashboardTopicDTO.getTopic().name(), "DASHBOARD");
            }
        }
        return ResponseEntity.ok("trigger Job success");
    }

    @PostMapping("/updateJobCron/{id}")
    public ResponseEntity<?> updateJobCron(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO == null || !quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD")) {
            return ResponseEntity.notFound().build();
        }
        quartzJobManager.updateJobCron(dashboardTopicDTO.getTopic().name(), "DASHBOARD", dashboardTopicDTO.getCronExpression());
        return ResponseEntity.ok("update Job Cron success");
    }

    @PostMapping("/triggerNow/{id}")
    public ResponseEntity<?> triggerNow(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO != null) {
            boolean exists = quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD");

            if (exists) {
                quartzJobManager.triggerNow(dashboardTopicDTO.getTopic().name(), "DASHBOARD");
            }
        }
        return ResponseEntity.ok("trigger Now success");
    }

    @PostMapping("/checkJobExists/{id}")
    public ResponseEntity<?> checkJobExists(@PathVariable Long id) throws SchedulerException {
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicService.findOne(id).orElse(null);
        if (dashboardTopicDTO != null && quartzJobManager.checkJobExists(dashboardTopicDTO.getTopic().name(), "DASHBOARD")) {
            return ResponseEntity.ok("Job Exists: true");
        } else {
            return ResponseEntity.ok("Job Exists: false");
        }
    }
}

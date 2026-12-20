package com.ocmms.cmms.web.rest.customer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.enumeration.Topic;
import com.ocmms.cmms.service.DashboardTopicQueryService;
import com.ocmms.cmms.service.DashboardTopicService;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria;
import com.ocmms.cmms.service.customer.QuartzJobManager;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import java.util.Collections;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.TriggerKey;
import org.quartz.impl.StdSchedulerFactory;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;

class QuartzJobControllerTest {

    private final QuartzJobManager manager = mock(QuartzJobManager.class);
    private final DashboardTopicQueryService queryService = mock(DashboardTopicQueryService.class);
    private final DashboardTopicService topicService = mock(DashboardTopicService.class);
    private QuartzJobController controller;
    private DashboardTopicDTO topic;

    @BeforeEach
    void setUp() {
        controller = new QuartzJobController(manager, queryService, topicService);
        topic = new DashboardTopicDTO();
        topic.setTopic(Topic.SHER);
        topic.setCronExpression("0 0 * * * ?");
    }

    @Test
    void initializesAllEnabledTopicsWithoutPageLimit() throws Exception {
        when(queryService.findByCriteria(any(DashboardTopicCriteria.class), eq(Pageable.unpaged()))).thenReturn(
            new PageImpl<>(Collections.nCopies(101, topic))
        );

        assertThat(controller.init().getStatusCode()).isEqualTo(HttpStatus.OK);

        verify(queryService).findByCriteria(
            argThat(criteria -> Boolean.TRUE.equals(criteria.getEnabled().getEquals())),
            eq(Pageable.unpaged())
        );
        verify(manager, times(101)).addJob(eq("SHER"), eq("DASHBOARD"), eq("0 0 * * * ?"), any(), any());
    }

    @Test
    void rejectsOperationsWhenTopicOrJobDoesNotExist() throws Exception {
        when(topicService.findOne(1L)).thenReturn(Optional.empty());
        assertThat(controller.resumeJob(1L).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(controller.pauseJob(1L).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(controller.updateJobCron(1L).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);

        when(topicService.findOne(1L)).thenReturn(Optional.of(topic));
        assertThat(controller.pauseJob(1L).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(controller.updateJobCron(1L).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        verify(manager, never()).pauseJob(any(), any());
        verify(manager, never()).updateJobCron(any(), any(), any());
    }

    @Test
    void startsPausesAndUpdatesTheSelectedJob() throws Exception {
        when(topicService.findOne(1L)).thenReturn(Optional.of(topic));
        when(manager.checkJobExists("SHER", "DASHBOARD")).thenReturn(true);

        assertThat(controller.resumeJob(1L).getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(controller.pauseJob(1L).getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(controller.updateJobCron(1L).getStatusCode()).isEqualTo(HttpStatus.OK);

        verify(manager).resumeJob("SHER", "DASHBOARD");
        verify(manager).pauseJob("SHER", "DASHBOARD");
        verify(manager).updateJobCron("SHER", "DASHBOARD", topic.getCronExpression());
    }

    @Test
    void startingAnUnscheduledTopicCreatesItsJob() throws Exception {
        when(topicService.findOne(1L)).thenReturn(Optional.of(topic));

        assertThat(controller.resumeJob(1L).getStatusCode()).isEqualTo(HttpStatus.OK);

        verify(manager).addJob(eq("SHER"), eq("DASHBOARD"), eq(topic.getCronExpression()), any(), any());
    }

    @Test
    void updatingAJobWithoutItsTriggerFails() throws Exception {
        Scheduler scheduler = mock(Scheduler.class);
        QuartzJobManager realManager = new QuartzJobManager(scheduler);

        assertThatThrownBy(() -> realManager.updateJobCron("SHER", "DASHBOARD", topic.getCronExpression()))
            .isInstanceOf(SchedulerException.class)
            .hasMessageContaining("Trigger does not exist");
    }

    @Test
    void updatingAStoppedJobKeepsItStopped() throws Exception {
        Scheduler scheduler = new StdSchedulerFactory().getScheduler();
        try {
            QuartzJobManager realManager = new QuartzJobManager(scheduler);
            realManager.addJob("SHER", "DASHBOARD", "0 0 0 1 1 ? 2099", TestJob.class, new JobDataMap());
            realManager.pauseJob("SHER", "DASHBOARD");
            realManager.updateJobCron("SHER", "DASHBOARD", "0 0 1 1 1 ? 2099");

            assertThat(scheduler.getTriggerState(TriggerKey.triggerKey("SHERTrigger", "DASHBOARD"))).isEqualTo(Trigger.TriggerState.PAUSED);
            realManager.resumeJob("SHER", "DASHBOARD");
            realManager.updateJobCron("SHER", "DASHBOARD", "0 0 2 1 1 ? 2099");
            assertThat(scheduler.getTriggerState(TriggerKey.triggerKey("SHERTrigger", "DASHBOARD"))).isEqualTo(Trigger.TriggerState.NORMAL);
        } finally {
            scheduler.shutdown(true);
        }
    }

    public static class TestJob implements Job {

        @Override
        public void execute(JobExecutionContext context) {}
    }
}

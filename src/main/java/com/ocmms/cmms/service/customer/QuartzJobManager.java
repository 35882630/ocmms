package com.ocmms.cmms.service.customer;

import org.quartz.CronScheduleBuilder;
import org.quartz.CronTrigger;
import org.quartz.Job;
import org.quartz.JobBuilder;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class QuartzJobManager {

    private static final Logger LOG = LoggerFactory.getLogger(QuartzJobManager.class);
    private final Scheduler scheduler;

    public QuartzJobManager(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    /**
     * 新增任务
     */
    public void addJob(String name, String group, String cronExpression, Class<? extends Job> jobClass, JobDataMap jobDataMap)
        throws SchedulerException {
        // 1. 构建JobDetail
        JobDetail jobDetail = JobBuilder.newJob(jobClass)
            .withIdentity(name, group)
            .usingJobData(jobDataMap) // 设置任务参数
            .storeDurably() // 即使没有触发器也保留
            .build();

        // 2. 构建CronTrigger
        CronTrigger trigger = TriggerBuilder.newTrigger()
            .withIdentity(name + "Trigger", group)
            .withSchedule(CronScheduleBuilder.cronSchedule(cronExpression))
            .forJob(name, group)
            .build();
        LOG.info("Corn Exp {}", cronExpression);
        // 3. 注册到调度器
        scheduler.scheduleJob(jobDetail, trigger);

        // 4. 如果调度器未启动，启动它
        if (!scheduler.isShutdown()) {
            scheduler.start();
        }
    }

    /**
     * 暂停一个任务
     */
    public void pauseJob(String name, String group) throws SchedulerException {
        JobKey jobKey = JobKey.jobKey(name, group);
        scheduler.pauseJob(jobKey);
    }

    /**
     * 恢复一个任务
     */
    public void resumeJob(String name, String group) throws SchedulerException {
        JobKey jobKey = JobKey.jobKey(name, group);
        scheduler.resumeJob(jobKey);
    }

    /**
     * 删除一个任务
     */
    public void deleteJob(String name, String group) throws SchedulerException {
        JobKey jobKey = JobKey.jobKey(name, group);
        scheduler.deleteJob(jobKey);
    }

    /**
     * 立即执行一个任务
     */
    public void triggerJob(String name, String group) throws SchedulerException {
        JobKey jobKey = JobKey.jobKey(name, group);
        scheduler.triggerJob(jobKey);
    }

    /**
     * 更新任务的 Cron 表达式
     */
    public void updateJobCron(String name, String group, String newCron) throws SchedulerException {
        TriggerKey triggerKey = TriggerKey.triggerKey(name + "Trigger", group);
        CronTrigger trigger = (CronTrigger) scheduler.getTrigger(triggerKey);
        if (trigger == null) {
            throw new SchedulerException("Trigger does not exist: " + triggerKey);
        }
        boolean paused = scheduler.getTriggerState(triggerKey) == Trigger.TriggerState.PAUSED;
        // 重新构建 Trigger
        CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule(newCron);
        Trigger newTrigger = trigger.getTriggerBuilder().withIdentity(triggerKey).withSchedule(scheduleBuilder).build();
        // 重新调度任务
        if (scheduler.rescheduleJob(triggerKey, newTrigger) == null) {
            throw new SchedulerException("Trigger no longer exists: " + triggerKey);
        }
        if (paused) {
            scheduler.pauseTrigger(triggerKey);
        }
    }

    /**
     * 立即执行一次（不修改原有调度）
     */
    public void triggerNow(String name, String group) throws SchedulerException {
        JobKey jobKey = JobKey.jobKey(name, group);
        scheduler.triggerJob(jobKey);
    }

    /**
     * 检查任务是否存在
     */
    public boolean checkJobExists(String name, String group) throws SchedulerException {
        JobKey jobKey = JobKey.jobKey(name, group);
        return scheduler.checkExists(jobKey);
    }
}

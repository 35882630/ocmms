package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DashboardTopicTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static DashboardTopic getDashboardTopicSample1() {
        return new DashboardTopic()
            .id(1L)
            .title("title1")
            .department("department1")
            .description("description1")
            .cronExpression("cronExpression1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static DashboardTopic getDashboardTopicSample2() {
        return new DashboardTopic()
            .id(2L)
            .title("title2")
            .department("department2")
            .description("description2")
            .cronExpression("cronExpression2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static DashboardTopic getDashboardTopicRandomSampleGenerator() {
        return new DashboardTopic()
            .id(longCount.incrementAndGet())
            .title(UUID.randomUUID().toString())
            .department(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .cronExpression(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

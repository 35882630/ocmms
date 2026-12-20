package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectPlanTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static ProjectPlan getProjectPlanSample1() {
        return new ProjectPlan()
            .id(1L)
            .planCode("planCode1")
            .versionNumber(1)
            .changeSummary("changeSummary1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProjectPlan getProjectPlanSample2() {
        return new ProjectPlan()
            .id(2L)
            .planCode("planCode2")
            .versionNumber(2)
            .changeSummary("changeSummary2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProjectPlan getProjectPlanRandomSampleGenerator() {
        return new ProjectPlan()
            .id(longCount.incrementAndGet())
            .planCode(UUID.randomUUID().toString())
            .versionNumber(intCount.incrementAndGet())
            .changeSummary(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

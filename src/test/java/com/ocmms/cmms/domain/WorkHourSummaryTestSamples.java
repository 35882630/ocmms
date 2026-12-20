package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WorkHourSummaryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static WorkHourSummary getWorkHourSummarySample1() {
        return new WorkHourSummary().id(1L).lateCount(1).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static WorkHourSummary getWorkHourSummarySample2() {
        return new WorkHourSummary().id(2L).lateCount(2).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static WorkHourSummary getWorkHourSummaryRandomSampleGenerator() {
        return new WorkHourSummary()
            .id(longCount.incrementAndGet())
            .lateCount(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

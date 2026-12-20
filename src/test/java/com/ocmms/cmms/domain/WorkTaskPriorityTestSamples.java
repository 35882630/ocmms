package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class WorkTaskPriorityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static WorkTaskPriority getWorkTaskPrioritySample1() {
        return new WorkTaskPriority()
            .id(1L)
            .priority("priority1")
            .schedule("schedule1")
            .complete("complete1")
            .description("description1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static WorkTaskPriority getWorkTaskPrioritySample2() {
        return new WorkTaskPriority()
            .id(2L)
            .priority("priority2")
            .schedule("schedule2")
            .complete("complete2")
            .description("description2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static WorkTaskPriority getWorkTaskPriorityRandomSampleGenerator() {
        return new WorkTaskPriority()
            .id(longCount.incrementAndGet())
            .priority(UUID.randomUUID().toString())
            .schedule(UUID.randomUUID().toString())
            .complete(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

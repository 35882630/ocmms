package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class WorkTaskTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static WorkTask getWorkTaskSample1() {
        return new WorkTask()
            .id(1L)
            .taskNumber("taskNumber1")
            .description("description1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static WorkTask getWorkTaskSample2() {
        return new WorkTask()
            .id(2L)
            .taskNumber("taskNumber2")
            .description("description2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static WorkTask getWorkTaskRandomSampleGenerator() {
        return new WorkTask()
            .id(longCount.incrementAndGet())
            .taskNumber(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

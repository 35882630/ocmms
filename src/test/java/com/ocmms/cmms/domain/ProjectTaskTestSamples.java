package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectTaskTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static ProjectTask getProjectTaskSample1() {
        return new ProjectTask()
            .id(1L)
            .taskCode("taskCode1")
            .wbsCode("wbsCode1")
            .name("name1")
            .sortOrder(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProjectTask getProjectTaskSample2() {
        return new ProjectTask()
            .id(2L)
            .taskCode("taskCode2")
            .wbsCode("wbsCode2")
            .name("name2")
            .sortOrder(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProjectTask getProjectTaskRandomSampleGenerator() {
        return new ProjectTask()
            .id(longCount.incrementAndGet())
            .taskCode(UUID.randomUUID().toString())
            .wbsCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .sortOrder(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MaintenanceExecutionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MaintenanceExecution getMaintenanceExecutionSample1() {
        return new MaintenanceExecution()
            .id(1L)
            .executionCode("executionCode1")
            .downtimeMinutes(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaintenanceExecution getMaintenanceExecutionSample2() {
        return new MaintenanceExecution()
            .id(2L)
            .executionCode("executionCode2")
            .downtimeMinutes(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaintenanceExecution getMaintenanceExecutionRandomSampleGenerator() {
        return new MaintenanceExecution()
            .id(longCount.incrementAndGet())
            .executionCode(UUID.randomUUID().toString())
            .downtimeMinutes(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

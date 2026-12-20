package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProductionShiftScheduleTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProductionShiftSchedule getProductionShiftScheduleSample1() {
        return new ProductionShiftSchedule()
            .id(1L)
            .scheduleCode("scheduleCode1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProductionShiftSchedule getProductionShiftScheduleSample2() {
        return new ProductionShiftSchedule()
            .id(2L)
            .scheduleCode("scheduleCode2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProductionShiftSchedule getProductionShiftScheduleRandomSampleGenerator() {
        return new ProductionShiftSchedule()
            .id(longCount.incrementAndGet())
            .scheduleCode(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

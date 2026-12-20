package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SafetyOperationDayTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static SafetyOperationDay getSafetyOperationDaySample1() {
        return new SafetyOperationDay().id(1L).days(1).memo("memo1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static SafetyOperationDay getSafetyOperationDaySample2() {
        return new SafetyOperationDay().id(2L).days(2).memo("memo2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static SafetyOperationDay getSafetyOperationDayRandomSampleGenerator() {
        return new SafetyOperationDay()
            .id(longCount.incrementAndGet())
            .days(intCount.incrementAndGet())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

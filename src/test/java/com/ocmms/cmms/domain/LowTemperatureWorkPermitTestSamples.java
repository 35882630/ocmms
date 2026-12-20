package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class LowTemperatureWorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static LowTemperatureWorkPermit getLowTemperatureWorkPermitSample1() {
        return new LowTemperatureWorkPermit()
            .id(1L)
            .exposureDurationMinutes(1)
            .warmUpBreakPlan("warmUpBreakPlan1")
            .emergencyWarmingPlan("emergencyWarmingPlan1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LowTemperatureWorkPermit getLowTemperatureWorkPermitSample2() {
        return new LowTemperatureWorkPermit()
            .id(2L)
            .exposureDurationMinutes(2)
            .warmUpBreakPlan("warmUpBreakPlan2")
            .emergencyWarmingPlan("emergencyWarmingPlan2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LowTemperatureWorkPermit getLowTemperatureWorkPermitRandomSampleGenerator() {
        return new LowTemperatureWorkPermit()
            .id(longCount.incrementAndGet())
            .exposureDurationMinutes(intCount.incrementAndGet())
            .warmUpBreakPlan(UUID.randomUUID().toString())
            .emergencyWarmingPlan(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

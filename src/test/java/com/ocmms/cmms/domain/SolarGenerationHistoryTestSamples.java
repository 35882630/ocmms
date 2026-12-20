package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SolarGenerationHistoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static SolarGenerationHistory getSolarGenerationHistorySample1() {
        return new SolarGenerationHistory().id(1L).faultCount(1).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static SolarGenerationHistory getSolarGenerationHistorySample2() {
        return new SolarGenerationHistory().id(2L).faultCount(2).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static SolarGenerationHistory getSolarGenerationHistoryRandomSampleGenerator() {
        return new SolarGenerationHistory()
            .id(longCount.incrementAndGet())
            .faultCount(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

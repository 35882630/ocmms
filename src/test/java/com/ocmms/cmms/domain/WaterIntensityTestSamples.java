package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class WaterIntensityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static WaterIntensity getWaterIntensitySample1() {
        return new WaterIntensity().id(1L).memo("memo1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static WaterIntensity getWaterIntensitySample2() {
        return new WaterIntensity().id(2L).memo("memo2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static WaterIntensity getWaterIntensityRandomSampleGenerator() {
        return new WaterIntensity()
            .id(longCount.incrementAndGet())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

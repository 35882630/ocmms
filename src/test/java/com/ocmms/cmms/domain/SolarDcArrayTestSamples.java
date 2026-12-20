package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SolarDcArrayTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static SolarDcArray getSolarDcArraySample1() {
        return new SolarDcArray()
            .id(1L)
            .arrayCode("arrayCode1")
            .stringCount(1)
            .modulesPerString(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SolarDcArray getSolarDcArraySample2() {
        return new SolarDcArray()
            .id(2L)
            .arrayCode("arrayCode2")
            .stringCount(2)
            .modulesPerString(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SolarDcArray getSolarDcArrayRandomSampleGenerator() {
        return new SolarDcArray()
            .id(longCount.incrementAndGet())
            .arrayCode(UUID.randomUUID().toString())
            .stringCount(intCount.incrementAndGet())
            .modulesPerString(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

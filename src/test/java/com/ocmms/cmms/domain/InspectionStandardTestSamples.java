package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class InspectionStandardTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static InspectionStandard getInspectionStandardSample1() {
        return new InspectionStandard()
            .id(1L)
            .standardCode("standardCode1")
            .name("name1")
            .version(1)
            .frequencyValue(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static InspectionStandard getInspectionStandardSample2() {
        return new InspectionStandard()
            .id(2L)
            .standardCode("standardCode2")
            .name("name2")
            .version(2)
            .frequencyValue(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static InspectionStandard getInspectionStandardRandomSampleGenerator() {
        return new InspectionStandard()
            .id(longCount.incrementAndGet())
            .standardCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .version(intCount.incrementAndGet())
            .frequencyValue(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

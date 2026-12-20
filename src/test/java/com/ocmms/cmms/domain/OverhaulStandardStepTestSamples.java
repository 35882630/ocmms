package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class OverhaulStandardStepTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static OverhaulStandardStep getOverhaulStandardStepSample1() {
        return new OverhaulStandardStep()
            .id(1L)
            .stepCode("stepCode1")
            .sequenceNumber(1)
            .name("name1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OverhaulStandardStep getOverhaulStandardStepSample2() {
        return new OverhaulStandardStep()
            .id(2L)
            .stepCode("stepCode2")
            .sequenceNumber(2)
            .name("name2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OverhaulStandardStep getOverhaulStandardStepRandomSampleGenerator() {
        return new OverhaulStandardStep()
            .id(longCount.incrementAndGet())
            .stepCode(UUID.randomUUID().toString())
            .sequenceNumber(intCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

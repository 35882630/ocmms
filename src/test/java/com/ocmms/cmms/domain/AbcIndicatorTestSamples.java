package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AbcIndicatorTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static AbcIndicator getAbcIndicatorSample1() {
        return new AbcIndicator()
            .id(1L)
            .riskLevel("riskLevel1")
            .description("description1")
            .status("status1")
            .indicator("indicator1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static AbcIndicator getAbcIndicatorSample2() {
        return new AbcIndicator()
            .id(2L)
            .riskLevel("riskLevel2")
            .description("description2")
            .status("status2")
            .indicator("indicator2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static AbcIndicator getAbcIndicatorRandomSampleGenerator() {
        return new AbcIndicator()
            .id(longCount.incrementAndGet())
            .riskLevel(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .status(UUID.randomUUID().toString())
            .indicator(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

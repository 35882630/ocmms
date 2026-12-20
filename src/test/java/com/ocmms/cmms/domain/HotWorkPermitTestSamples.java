package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class HotWorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static HotWorkPermit getHotWorkPermitSample1() {
        return new HotWorkPermit()
            .id(1L)
            .activityType("activityType1")
            .fireWatchName("fireWatchName1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static HotWorkPermit getHotWorkPermitSample2() {
        return new HotWorkPermit()
            .id(2L)
            .activityType("activityType2")
            .fireWatchName("fireWatchName2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static HotWorkPermit getHotWorkPermitRandomSampleGenerator() {
        return new HotWorkPermit()
            .id(longCount.incrementAndGet())
            .activityType(UUID.randomUUID().toString())
            .fireWatchName(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

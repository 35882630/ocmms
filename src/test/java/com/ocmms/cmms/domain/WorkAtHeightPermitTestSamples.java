package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class WorkAtHeightPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static WorkAtHeightPermit getWorkAtHeightPermitSample1() {
        return new WorkAtHeightPermit().id(1L).rescuePlan("rescuePlan1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static WorkAtHeightPermit getWorkAtHeightPermitSample2() {
        return new WorkAtHeightPermit().id(2L).rescuePlan("rescuePlan2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static WorkAtHeightPermit getWorkAtHeightPermitRandomSampleGenerator() {
        return new WorkAtHeightPermit()
            .id(longCount.incrementAndGet())
            .rescuePlan(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

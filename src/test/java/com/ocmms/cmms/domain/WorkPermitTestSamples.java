package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class WorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static WorkPermit getWorkPermitSample1() {
        return new WorkPermit()
            .id(1L)
            .permitNumber("permitNumber1")
            .title("title1")
            .workDescription("workDescription1")
            .worksite("worksite1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static WorkPermit getWorkPermitSample2() {
        return new WorkPermit()
            .id(2L)
            .permitNumber("permitNumber2")
            .title("title2")
            .workDescription("workDescription2")
            .worksite("worksite2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static WorkPermit getWorkPermitRandomSampleGenerator() {
        return new WorkPermit()
            .id(longCount.incrementAndGet())
            .permitNumber(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .workDescription(UUID.randomUUID().toString())
            .worksite(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

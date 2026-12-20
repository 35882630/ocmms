package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WorkPermitPpeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static WorkPermitPpe getWorkPermitPpeSample1() {
        return new WorkPermitPpe()
            .id(1L)
            .quantityRequired(1)
            .verificationNote("verificationNote1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static WorkPermitPpe getWorkPermitPpeSample2() {
        return new WorkPermitPpe()
            .id(2L)
            .quantityRequired(2)
            .verificationNote("verificationNote2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static WorkPermitPpe getWorkPermitPpeRandomSampleGenerator() {
        return new WorkPermitPpe()
            .id(longCount.incrementAndGet())
            .quantityRequired(intCount.incrementAndGet())
            .verificationNote(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

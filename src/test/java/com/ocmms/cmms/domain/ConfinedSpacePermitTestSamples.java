package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ConfinedSpacePermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ConfinedSpacePermit getConfinedSpacePermitSample1() {
        return new ConfinedSpacePermit()
            .id(1L)
            .spaceDescription("spaceDescription1")
            .attendantName("attendantName1")
            .rescuePlan("rescuePlan1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ConfinedSpacePermit getConfinedSpacePermitSample2() {
        return new ConfinedSpacePermit()
            .id(2L)
            .spaceDescription("spaceDescription2")
            .attendantName("attendantName2")
            .rescuePlan("rescuePlan2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ConfinedSpacePermit getConfinedSpacePermitRandomSampleGenerator() {
        return new ConfinedSpacePermit()
            .id(longCount.incrementAndGet())
            .spaceDescription(UUID.randomUUID().toString())
            .attendantName(UUID.randomUUID().toString())
            .rescuePlan(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

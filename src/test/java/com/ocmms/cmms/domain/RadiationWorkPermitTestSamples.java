package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class RadiationWorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static RadiationWorkPermit getRadiationWorkPermitSample1() {
        return new RadiationWorkPermit()
            .id(1L)
            .radiationSource("radiationSource1")
            .radiationSafetyOfficer("radiationSafetyOfficer1")
            .emergencyPlan("emergencyPlan1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static RadiationWorkPermit getRadiationWorkPermitSample2() {
        return new RadiationWorkPermit()
            .id(2L)
            .radiationSource("radiationSource2")
            .radiationSafetyOfficer("radiationSafetyOfficer2")
            .emergencyPlan("emergencyPlan2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static RadiationWorkPermit getRadiationWorkPermitRandomSampleGenerator() {
        return new RadiationWorkPermit()
            .id(longCount.incrementAndGet())
            .radiationSource(UUID.randomUUID().toString())
            .radiationSafetyOfficer(UUID.randomUUID().toString())
            .emergencyPlan(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

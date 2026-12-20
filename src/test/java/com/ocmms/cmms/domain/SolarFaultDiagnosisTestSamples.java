package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class SolarFaultDiagnosisTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static SolarFaultDiagnosis getSolarFaultDiagnosisSample1() {
        return new SolarFaultDiagnosis()
            .id(1L)
            .summary("summary1")
            .recommendation("recommendation1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SolarFaultDiagnosis getSolarFaultDiagnosisSample2() {
        return new SolarFaultDiagnosis()
            .id(2L)
            .summary("summary2")
            .recommendation("recommendation2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SolarFaultDiagnosis getSolarFaultDiagnosisRandomSampleGenerator() {
        return new SolarFaultDiagnosis()
            .id(longCount.incrementAndGet())
            .summary(UUID.randomUUID().toString())
            .recommendation(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

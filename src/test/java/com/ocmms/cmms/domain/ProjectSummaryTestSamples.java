package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectSummaryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProjectSummary getProjectSummarySample1() {
        return new ProjectSummary().id(1L).summaryCode("summaryCode1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static ProjectSummary getProjectSummarySample2() {
        return new ProjectSummary().id(2L).summaryCode("summaryCode2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static ProjectSummary getProjectSummaryRandomSampleGenerator() {
        return new ProjectSummary()
            .id(longCount.incrementAndGet())
            .summaryCode(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

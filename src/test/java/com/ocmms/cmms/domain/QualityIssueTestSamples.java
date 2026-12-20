package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class QualityIssueTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static QualityIssue getQualityIssueSample1() {
        return new QualityIssue().id(1L).memo("memo1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static QualityIssue getQualityIssueSample2() {
        return new QualityIssue().id(2L).memo("memo2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static QualityIssue getQualityIssueRandomSampleGenerator() {
        return new QualityIssue()
            .id(longCount.incrementAndGet())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

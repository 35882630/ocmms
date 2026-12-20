package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EhssCriticalTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static EhssCriticalType getEhssCriticalTypeSample1() {
        return new EhssCriticalType()
            .id(1L)
            .code("code1")
            .description("description1")
            .riskMatrix("riskMatrix1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static EhssCriticalType getEhssCriticalTypeSample2() {
        return new EhssCriticalType()
            .id(2L)
            .code("code2")
            .description("description2")
            .riskMatrix("riskMatrix2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static EhssCriticalType getEhssCriticalTypeRandomSampleGenerator() {
        return new EhssCriticalType()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .riskMatrix(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

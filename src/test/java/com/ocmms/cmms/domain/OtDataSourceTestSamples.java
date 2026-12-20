package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OtDataSourceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static OtDataSource getOtDataSourceSample1() {
        return new OtDataSource()
            .id(1L)
            .name("name1")
            .connectionString("connectionString1")
            .description("description1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OtDataSource getOtDataSourceSample2() {
        return new OtDataSource()
            .id(2L)
            .name("name2")
            .connectionString("connectionString2")
            .description("description2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OtDataSource getOtDataSourceRandomSampleGenerator() {
        return new OtDataSource()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .connectionString(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

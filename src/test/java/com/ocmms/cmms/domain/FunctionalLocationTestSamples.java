package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FunctionalLocationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static FunctionalLocation getFunctionalLocationSample1() {
        return new FunctionalLocation()
            .id(1L)
            .tag("tag1")
            .description("description1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static FunctionalLocation getFunctionalLocationSample2() {
        return new FunctionalLocation()
            .id(2L)
            .tag("tag2")
            .description("description2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static FunctionalLocation getFunctionalLocationRandomSampleGenerator() {
        return new FunctionalLocation()
            .id(longCount.incrementAndGet())
            .tag(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

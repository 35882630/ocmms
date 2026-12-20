package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PpeTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static PpeType getPpeTypeSample1() {
        return new PpeType()
            .id(1L)
            .ppeCode("ppeCode1")
            .name("name1")
            .description("description1")
            .standard("standard1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static PpeType getPpeTypeSample2() {
        return new PpeType()
            .id(2L)
            .ppeCode("ppeCode2")
            .name("name2")
            .description("description2")
            .standard("standard2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static PpeType getPpeTypeRandomSampleGenerator() {
        return new PpeType()
            .id(longCount.incrementAndGet())
            .ppeCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .standard(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

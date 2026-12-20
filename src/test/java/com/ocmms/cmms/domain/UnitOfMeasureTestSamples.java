package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class UnitOfMeasureTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static UnitOfMeasure getUnitOfMeasureSample1() {
        return new UnitOfMeasure()
            .id(1L)
            .symbol("symbol1")
            .unit("unit1")
            .system("system1")
            .type("type1")
            .description("description1")
            .measurement("measurement1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static UnitOfMeasure getUnitOfMeasureSample2() {
        return new UnitOfMeasure()
            .id(2L)
            .symbol("symbol2")
            .unit("unit2")
            .system("system2")
            .type("type2")
            .description("description2")
            .measurement("measurement2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static UnitOfMeasure getUnitOfMeasureRandomSampleGenerator() {
        return new UnitOfMeasure()
            .id(longCount.incrementAndGet())
            .symbol(UUID.randomUUID().toString())
            .unit(UUID.randomUUID().toString())
            .system(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .measurement(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

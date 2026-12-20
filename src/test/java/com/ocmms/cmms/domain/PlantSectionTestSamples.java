package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PlantSectionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static PlantSection getPlantSectionSample1() {
        return new PlantSection()
            .id(1L)
            .description("description1")
            .code("code1")
            .sectionPhoneNumber("sectionPhoneNumber1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static PlantSection getPlantSectionSample2() {
        return new PlantSection()
            .id(2L)
            .description("description2")
            .code("code2")
            .sectionPhoneNumber("sectionPhoneNumber2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static PlantSection getPlantSectionRandomSampleGenerator() {
        return new PlantSection()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .code(UUID.randomUUID().toString())
            .sectionPhoneNumber(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

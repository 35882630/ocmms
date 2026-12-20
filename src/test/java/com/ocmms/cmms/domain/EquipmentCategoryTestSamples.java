package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EquipmentCategoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static EquipmentCategory getEquipmentCategorySample1() {
        return new EquipmentCategory()
            .id(1L)
            .description("description1")
            .code("code1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static EquipmentCategory getEquipmentCategorySample2() {
        return new EquipmentCategory()
            .id(2L)
            .description("description2")
            .code("code2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static EquipmentCategory getEquipmentCategoryRandomSampleGenerator() {
        return new EquipmentCategory()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .code(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

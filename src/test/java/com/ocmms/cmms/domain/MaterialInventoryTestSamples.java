package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialInventoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialInventory getMaterialInventorySample1() {
        return new MaterialInventory()
            .id(1L)
            .shelfLifeDay(1L)
            .code("code1")
            .name("name1")
            .shortDescription("shortDescription1")
            .longDescription("longDescription1")
            .instockRequirement("instockRequirement1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialInventory getMaterialInventorySample2() {
        return new MaterialInventory()
            .id(2L)
            .shelfLifeDay(2L)
            .code("code2")
            .name("name2")
            .shortDescription("shortDescription2")
            .longDescription("longDescription2")
            .instockRequirement("instockRequirement2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialInventory getMaterialInventoryRandomSampleGenerator() {
        return new MaterialInventory()
            .id(longCount.incrementAndGet())
            .shelfLifeDay(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .shortDescription(UUID.randomUUID().toString())
            .longDescription(UUID.randomUUID().toString())
            .instockRequirement(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

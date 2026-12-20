package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialInventoryCountTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialInventoryCount getMaterialInventoryCountSample1() {
        return new MaterialInventoryCount()
            .id(1L)
            .inventoryCode("inventoryCode1")
            .name("name1")
            .scopeDescription("scopeDescription1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialInventoryCount getMaterialInventoryCountSample2() {
        return new MaterialInventoryCount()
            .id(2L)
            .inventoryCode("inventoryCode2")
            .name("name2")
            .scopeDescription("scopeDescription2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialInventoryCount getMaterialInventoryCountRandomSampleGenerator() {
        return new MaterialInventoryCount()
            .id(longCount.incrementAndGet())
            .inventoryCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .scopeDescription(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

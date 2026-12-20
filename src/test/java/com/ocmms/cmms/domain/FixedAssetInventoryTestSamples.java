package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FixedAssetInventoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static FixedAssetInventory getFixedAssetInventorySample1() {
        return new FixedAssetInventory()
            .id(1L)
            .inventoryCode("inventoryCode1")
            .name("name1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static FixedAssetInventory getFixedAssetInventorySample2() {
        return new FixedAssetInventory()
            .id(2L)
            .inventoryCode("inventoryCode2")
            .name("name2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static FixedAssetInventory getFixedAssetInventoryRandomSampleGenerator() {
        return new FixedAssetInventory()
            .id(longCount.incrementAndGet())
            .inventoryCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

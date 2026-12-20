package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class FixedAssetTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static FixedAsset getFixedAssetSample1() {
        return new FixedAsset()
            .id(1L)
            .assetCode("assetCode1")
            .description("description1")
            .localDescription("localDescription1")
            .depreciationYear(1)
            .projectNumber("projectNumber1")
            .contract("contract1")
            .department("department1")
            .location("location1")
            .room("room1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static FixedAsset getFixedAssetSample2() {
        return new FixedAsset()
            .id(2L)
            .assetCode("assetCode2")
            .description("description2")
            .localDescription("localDescription2")
            .depreciationYear(2)
            .projectNumber("projectNumber2")
            .contract("contract2")
            .department("department2")
            .location("location2")
            .room("room2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static FixedAsset getFixedAssetRandomSampleGenerator() {
        return new FixedAsset()
            .id(longCount.incrementAndGet())
            .assetCode(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .localDescription(UUID.randomUUID().toString())
            .depreciationYear(intCount.incrementAndGet())
            .projectNumber(UUID.randomUUID().toString())
            .contract(UUID.randomUUID().toString())
            .department(UUID.randomUUID().toString())
            .location(UUID.randomUUID().toString())
            .room(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EquipmentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Equipment getEquipmentSample1() {
        return new Equipment()
            .id(1L)
            .tag("tag1")
            .description("description1")
            .modelNumber("modelNumber1")
            .serialNumber("serialNumber1")
            .memo("memo1")
            .dimension("dimension1")
            .grossWeight("grossWeight1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static Equipment getEquipmentSample2() {
        return new Equipment()
            .id(2L)
            .tag("tag2")
            .description("description2")
            .modelNumber("modelNumber2")
            .serialNumber("serialNumber2")
            .memo("memo2")
            .dimension("dimension2")
            .grossWeight("grossWeight2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static Equipment getEquipmentRandomSampleGenerator() {
        return new Equipment()
            .id(longCount.incrementAndGet())
            .tag(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .modelNumber(UUID.randomUUID().toString())
            .serialNumber(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .dimension(UUID.randomUUID().toString())
            .grossWeight(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

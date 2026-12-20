package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class InspectionStandardItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static InspectionStandardItem getInspectionStandardItemSample1() {
        return new InspectionStandardItem()
            .id(1L)
            .itemCode("itemCode1")
            .itemName("itemName1")
            .inspectionPoint("inspectionPoint1")
            .unit("unit1")
            .sequenceNumber(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static InspectionStandardItem getInspectionStandardItemSample2() {
        return new InspectionStandardItem()
            .id(2L)
            .itemCode("itemCode2")
            .itemName("itemName2")
            .inspectionPoint("inspectionPoint2")
            .unit("unit2")
            .sequenceNumber(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static InspectionStandardItem getInspectionStandardItemRandomSampleGenerator() {
        return new InspectionStandardItem()
            .id(longCount.incrementAndGet())
            .itemCode(UUID.randomUUID().toString())
            .itemName(UUID.randomUUID().toString())
            .inspectionPoint(UUID.randomUUID().toString())
            .unit(UUID.randomUUID().toString())
            .sequenceNumber(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

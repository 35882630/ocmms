package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class FixedAssetInventoryItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static FixedAssetInventoryItem getFixedAssetInventoryItemSample1() {
        return new FixedAssetInventoryItem()
            .id(1L)
            .lineNumber(1)
            .expectedDepartment("expectedDepartment1")
            .actualDepartment("actualDepartment1")
            .expectedLocation("expectedLocation1")
            .actualLocation("actualLocation1")
            .expectedRoom("expectedRoom1")
            .actualRoom("actualRoom1")
            .expectedCustodian("expectedCustodian1")
            .actualCustodian("actualCustodian1")
            .expectedAssetStatus("expectedAssetStatus1")
            .observedAssetCode("observedAssetCode1")
            .observedDescription("observedDescription1")
            .observedSerialNumber("observedSerialNumber1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static FixedAssetInventoryItem getFixedAssetInventoryItemSample2() {
        return new FixedAssetInventoryItem()
            .id(2L)
            .lineNumber(2)
            .expectedDepartment("expectedDepartment2")
            .actualDepartment("actualDepartment2")
            .expectedLocation("expectedLocation2")
            .actualLocation("actualLocation2")
            .expectedRoom("expectedRoom2")
            .actualRoom("actualRoom2")
            .expectedCustodian("expectedCustodian2")
            .actualCustodian("actualCustodian2")
            .expectedAssetStatus("expectedAssetStatus2")
            .observedAssetCode("observedAssetCode2")
            .observedDescription("observedDescription2")
            .observedSerialNumber("observedSerialNumber2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static FixedAssetInventoryItem getFixedAssetInventoryItemRandomSampleGenerator() {
        return new FixedAssetInventoryItem()
            .id(longCount.incrementAndGet())
            .lineNumber(intCount.incrementAndGet())
            .expectedDepartment(UUID.randomUUID().toString())
            .actualDepartment(UUID.randomUUID().toString())
            .expectedLocation(UUID.randomUUID().toString())
            .actualLocation(UUID.randomUUID().toString())
            .expectedRoom(UUID.randomUUID().toString())
            .actualRoom(UUID.randomUUID().toString())
            .expectedCustodian(UUID.randomUUID().toString())
            .actualCustodian(UUID.randomUUID().toString())
            .expectedAssetStatus(UUID.randomUUID().toString())
            .observedAssetCode(UUID.randomUUID().toString())
            .observedDescription(UUID.randomUUID().toString())
            .observedSerialNumber(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

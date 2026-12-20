package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialInventoryCountItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MaterialInventoryCountItem getMaterialInventoryCountItemSample1() {
        return new MaterialInventoryCountItem()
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
            .expectedMaterialStatus("expectedMaterialStatus1")
            .observedMaterialCode("observedMaterialCode1")
            .observedDescription("observedDescription1")
            .observedSerialNumber("observedSerialNumber1")
            .notes("notes1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialInventoryCountItem getMaterialInventoryCountItemSample2() {
        return new MaterialInventoryCountItem()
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
            .expectedMaterialStatus("expectedMaterialStatus2")
            .observedMaterialCode("observedMaterialCode2")
            .observedDescription("observedDescription2")
            .observedSerialNumber("observedSerialNumber2")
            .notes("notes2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialInventoryCountItem getMaterialInventoryCountItemRandomSampleGenerator() {
        return new MaterialInventoryCountItem()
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
            .expectedMaterialStatus(UUID.randomUUID().toString())
            .observedMaterialCode(UUID.randomUUID().toString())
            .observedDescription(UUID.randomUUID().toString())
            .observedSerialNumber(UUID.randomUUID().toString())
            .notes(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

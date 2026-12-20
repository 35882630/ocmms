package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AccessControlDoorTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static AccessControlDoor getAccessControlDoorSample1() {
        return new AccessControlDoor()
            .id(1L)
            .doorIndexCode("doorIndexCode1")
            .doorName("doorName1")
            .memo("memo1")
            .description("description1")
            .inAndOutType("inAndOutType1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static AccessControlDoor getAccessControlDoorSample2() {
        return new AccessControlDoor()
            .id(2L)
            .doorIndexCode("doorIndexCode2")
            .doorName("doorName2")
            .memo("memo2")
            .description("description2")
            .inAndOutType("inAndOutType2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static AccessControlDoor getAccessControlDoorRandomSampleGenerator() {
        return new AccessControlDoor()
            .id(longCount.incrementAndGet())
            .doorIndexCode(UUID.randomUUID().toString())
            .doorName(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .inAndOutType(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

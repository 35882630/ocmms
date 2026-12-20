package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DoorAccessEventTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static DoorAccessEvent getDoorAccessEventSample1() {
        return new DoorAccessEvent()
            .id(1L)
            .eventId("eventId1")
            .eventName("eventName1")
            .personId("personId1")
            .cardNo("cardNo1")
            .personName("personName1")
            .orgIndexCode("orgIndexCode1")
            .orgName("orgName1")
            .doorName("doorName1")
            .doorIndexCode("doorIndexCode1")
            .doorRegionIndexCode("doorRegionIndexCode1")
            .eventType("eventType1")
            .readerDevIndexCode("readerDevIndexCode1")
            .readerDevName("readerDevName1")
            .devIndexCode("devIndexCode1")
            .jobNo("jobNo1")
            .inAndOutType("inAndOutType1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static DoorAccessEvent getDoorAccessEventSample2() {
        return new DoorAccessEvent()
            .id(2L)
            .eventId("eventId2")
            .eventName("eventName2")
            .personId("personId2")
            .cardNo("cardNo2")
            .personName("personName2")
            .orgIndexCode("orgIndexCode2")
            .orgName("orgName2")
            .doorName("doorName2")
            .doorIndexCode("doorIndexCode2")
            .doorRegionIndexCode("doorRegionIndexCode2")
            .eventType("eventType2")
            .readerDevIndexCode("readerDevIndexCode2")
            .readerDevName("readerDevName2")
            .devIndexCode("devIndexCode2")
            .jobNo("jobNo2")
            .inAndOutType("inAndOutType2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static DoorAccessEvent getDoorAccessEventRandomSampleGenerator() {
        return new DoorAccessEvent()
            .id(longCount.incrementAndGet())
            .eventId(UUID.randomUUID().toString())
            .eventName(UUID.randomUUID().toString())
            .personId(UUID.randomUUID().toString())
            .cardNo(UUID.randomUUID().toString())
            .personName(UUID.randomUUID().toString())
            .orgIndexCode(UUID.randomUUID().toString())
            .orgName(UUID.randomUUID().toString())
            .doorName(UUID.randomUUID().toString())
            .doorIndexCode(UUID.randomUUID().toString())
            .doorRegionIndexCode(UUID.randomUUID().toString())
            .eventType(UUID.randomUUID().toString())
            .readerDevIndexCode(UUID.randomUUID().toString())
            .readerDevName(UUID.randomUUID().toString())
            .devIndexCode(UUID.randomUUID().toString())
            .jobNo(UUID.randomUUID().toString())
            .inAndOutType(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

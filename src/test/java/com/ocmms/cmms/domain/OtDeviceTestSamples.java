package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OtDeviceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static OtDevice getOtDeviceSample1() {
        return new OtDevice()
            .id(1L)
            .description("description1")
            .name("name1")
            .ipAddress("ipAddress1")
            .memo("memo1")
            .model("model1")
            .location("location1")
            .subnetMask("subnetMask1")
            .userName("userName1")
            .password("password1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OtDevice getOtDeviceSample2() {
        return new OtDevice()
            .id(2L)
            .description("description2")
            .name("name2")
            .ipAddress("ipAddress2")
            .memo("memo2")
            .model("model2")
            .location("location2")
            .subnetMask("subnetMask2")
            .userName("userName2")
            .password("password2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OtDevice getOtDeviceRandomSampleGenerator() {
        return new OtDevice()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .ipAddress(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .model(UUID.randomUUID().toString())
            .location(UUID.randomUUID().toString())
            .subnetMask(UUID.randomUUID().toString())
            .userName(UUID.randomUUID().toString())
            .password(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

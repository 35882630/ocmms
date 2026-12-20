package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class UtilityMeterTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static UtilityMeter getUtilityMeterSample1() {
        return new UtilityMeter()
            .id(1L)
            .meterCode("meterCode1")
            .name("name1")
            .serialNumber("serialNumber1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static UtilityMeter getUtilityMeterSample2() {
        return new UtilityMeter()
            .id(2L)
            .meterCode("meterCode2")
            .name("name2")
            .serialNumber("serialNumber2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static UtilityMeter getUtilityMeterRandomSampleGenerator() {
        return new UtilityMeter()
            .id(longCount.incrementAndGet())
            .meterCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .serialNumber(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

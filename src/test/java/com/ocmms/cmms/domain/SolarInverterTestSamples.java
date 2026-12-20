package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SolarInverterTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static SolarInverter getSolarInverterSample1() {
        return new SolarInverter()
            .id(1L)
            .inverterCode("inverterCode1")
            .serialNumber("serialNumber1")
            .manufacturer("manufacturer1")
            .model("model1")
            .mpptCount(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SolarInverter getSolarInverterSample2() {
        return new SolarInverter()
            .id(2L)
            .inverterCode("inverterCode2")
            .serialNumber("serialNumber2")
            .manufacturer("manufacturer2")
            .model("model2")
            .mpptCount(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SolarInverter getSolarInverterRandomSampleGenerator() {
        return new SolarInverter()
            .id(longCount.incrementAndGet())
            .inverterCode(UUID.randomUUID().toString())
            .serialNumber(UUID.randomUUID().toString())
            .manufacturer(UUID.randomUUID().toString())
            .model(UUID.randomUUID().toString())
            .mpptCount(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

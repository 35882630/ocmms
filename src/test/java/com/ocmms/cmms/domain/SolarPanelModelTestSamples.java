package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SolarPanelModelTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static SolarPanelModel getSolarPanelModelSample1() {
        return new SolarPanelModel()
            .id(1L)
            .modelCode("modelCode1")
            .manufacturer("manufacturer1")
            .model("model1")
            .warrantyYears(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SolarPanelModel getSolarPanelModelSample2() {
        return new SolarPanelModel()
            .id(2L)
            .modelCode("modelCode2")
            .manufacturer("manufacturer2")
            .model("model2")
            .warrantyYears(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SolarPanelModel getSolarPanelModelRandomSampleGenerator() {
        return new SolarPanelModel()
            .id(longCount.incrementAndGet())
            .modelCode(UUID.randomUUID().toString())
            .manufacturer(UUID.randomUUID().toString())
            .model(UUID.randomUUID().toString())
            .warrantyYears(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

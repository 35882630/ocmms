package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ElectricityConsumptionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ElectricityConsumption getElectricityConsumptionSample1() {
        return new ElectricityConsumption().id(1L).memo("memo1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static ElectricityConsumption getElectricityConsumptionSample2() {
        return new ElectricityConsumption().id(2L).memo("memo2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static ElectricityConsumption getElectricityConsumptionRandomSampleGenerator() {
        return new ElectricityConsumption()
            .id(longCount.incrementAndGet())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

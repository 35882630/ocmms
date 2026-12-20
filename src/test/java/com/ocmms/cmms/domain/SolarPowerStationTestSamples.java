package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class SolarPowerStationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static SolarPowerStation getSolarPowerStationSample1() {
        return new SolarPowerStation()
            .id(1L)
            .stationCode("stationCode1")
            .name("name1")
            .location("location1")
            .timezone("timezone1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SolarPowerStation getSolarPowerStationSample2() {
        return new SolarPowerStation()
            .id(2L)
            .stationCode("stationCode2")
            .name("name2")
            .location("location2")
            .timezone("timezone2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SolarPowerStation getSolarPowerStationRandomSampleGenerator() {
        return new SolarPowerStation()
            .id(longCount.incrementAndGet())
            .stationCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .location(UUID.randomUUID().toString())
            .timezone(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

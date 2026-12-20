package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class SolarDcArrayRealtimeDataTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static SolarDcArrayRealtimeData getSolarDcArrayRealtimeDataSample1() {
        return new SolarDcArrayRealtimeData().id(1L).alarmCode("alarmCode1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static SolarDcArrayRealtimeData getSolarDcArrayRealtimeDataSample2() {
        return new SolarDcArrayRealtimeData().id(2L).alarmCode("alarmCode2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static SolarDcArrayRealtimeData getSolarDcArrayRealtimeDataRandomSampleGenerator() {
        return new SolarDcArrayRealtimeData()
            .id(longCount.incrementAndGet())
            .alarmCode(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

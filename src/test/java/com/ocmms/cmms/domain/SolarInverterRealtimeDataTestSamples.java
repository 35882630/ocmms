package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class SolarInverterRealtimeDataTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static SolarInverterRealtimeData getSolarInverterRealtimeDataSample1() {
        return new SolarInverterRealtimeData()
            .id(1L)
            .faultCode("faultCode1")
            .dataQuality("dataQuality1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SolarInverterRealtimeData getSolarInverterRealtimeDataSample2() {
        return new SolarInverterRealtimeData()
            .id(2L)
            .faultCode("faultCode2")
            .dataQuality("dataQuality2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SolarInverterRealtimeData getSolarInverterRealtimeDataRandomSampleGenerator() {
        return new SolarInverterRealtimeData()
            .id(longCount.incrementAndGet())
            .faultCode(UUID.randomUUID().toString())
            .dataQuality(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ObservationHazardousTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ObservationHazardous getObservationHazardousSample1() {
        return new ObservationHazardous()
            .id(1L)
            .description("description1")
            .memo("memo1")
            .code("code1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ObservationHazardous getObservationHazardousSample2() {
        return new ObservationHazardous()
            .id(2L)
            .description("description2")
            .memo("memo2")
            .code("code2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ObservationHazardous getObservationHazardousRandomSampleGenerator() {
        return new ObservationHazardous()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .code(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

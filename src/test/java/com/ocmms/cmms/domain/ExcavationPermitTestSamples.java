package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ExcavationPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ExcavationPermit getExcavationPermitSample1() {
        return new ExcavationPermit().id(1L).soilType("soilType1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static ExcavationPermit getExcavationPermitSample2() {
        return new ExcavationPermit().id(2L).soilType("soilType2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static ExcavationPermit getExcavationPermitRandomSampleGenerator() {
        return new ExcavationPermit()
            .id(longCount.incrementAndGet())
            .soilType(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

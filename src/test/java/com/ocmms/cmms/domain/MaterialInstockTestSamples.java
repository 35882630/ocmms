package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialInstockTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialInstock getMaterialInstockSample1() {
        return new MaterialInstock().id(1L).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialInstock getMaterialInstockSample2() {
        return new MaterialInstock().id(2L).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialInstock getMaterialInstockRandomSampleGenerator() {
        return new MaterialInstock()
            .id(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialStockLineTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialStockLine getMaterialStockLineSample1() {
        return new MaterialStockLine().id(1L).snapshotRevision(1L).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialStockLine getMaterialStockLineSample2() {
        return new MaterialStockLine().id(2L).snapshotRevision(2L).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialStockLine getMaterialStockLineRandomSampleGenerator() {
        return new MaterialStockLine()
            .id(longCount.incrementAndGet())
            .snapshotRevision(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

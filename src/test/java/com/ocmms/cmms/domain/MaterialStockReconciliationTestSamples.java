package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialStockReconciliationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialStockReconciliation getMaterialStockReconciliationSample1() {
        return new MaterialStockReconciliation()
            .id(1L)
            .entityType("entityType1")
            .entityId(1L)
            .reconciledBy("reconciledBy1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialStockReconciliation getMaterialStockReconciliationSample2() {
        return new MaterialStockReconciliation()
            .id(2L)
            .entityType("entityType2")
            .entityId(2L)
            .reconciledBy("reconciledBy2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialStockReconciliation getMaterialStockReconciliationRandomSampleGenerator() {
        return new MaterialStockReconciliation()
            .id(longCount.incrementAndGet())
            .entityType(UUID.randomUUID().toString())
            .entityId(longCount.incrementAndGet())
            .reconciledBy(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

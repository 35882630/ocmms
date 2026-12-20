package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialStockBalanceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialStockBalance getMaterialStockBalanceSample1() {
        return new MaterialStockBalance().id(1L).revision(1L).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialStockBalance getMaterialStockBalanceSample2() {
        return new MaterialStockBalance().id(2L).revision(2L).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialStockBalance getMaterialStockBalanceRandomSampleGenerator() {
        return new MaterialStockBalance()
            .id(longCount.incrementAndGet())
            .revision(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

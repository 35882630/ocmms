package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProductionRecordTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProductionRecord getProductionRecordSample1() {
        return new ProductionRecord()
            .id(1L)
            .recordCode("recordCode1")
            .productCode("productCode1")
            .productName("productName1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProductionRecord getProductionRecordSample2() {
        return new ProductionRecord()
            .id(2L)
            .recordCode("recordCode2")
            .productCode("productCode2")
            .productName("productName2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProductionRecord getProductionRecordRandomSampleGenerator() {
        return new ProductionRecord()
            .id(longCount.incrementAndGet())
            .recordCode(UUID.randomUUID().toString())
            .productCode(UUID.randomUUID().toString())
            .productName(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PurchaseRequestCategoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static PurchaseRequestCategory getPurchaseRequestCategorySample1() {
        return new PurchaseRequestCategory()
            .id(1L)
            .code("code1")
            .description("description1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static PurchaseRequestCategory getPurchaseRequestCategorySample2() {
        return new PurchaseRequestCategory()
            .id(2L)
            .code("code2")
            .description("description2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static PurchaseRequestCategory getPurchaseRequestCategoryRandomSampleGenerator() {
        return new PurchaseRequestCategory()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProcessOrderTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProcessOrder getProcessOrderSample1() {
        return new ProcessOrder()
            .id(1L)
            .processOrder("processOrder1")
            .recipeGroup("recipeGroup1")
            .recipeGroupDesc("recipeGroupDesc1")
            .productMaterial("productMaterial1")
            .productMaterialDesc("productMaterialDesc1")
            .productBatch("productBatch1")
            .grade("grade1")
            .color("color1")
            .mrpController("mrpController1")
            .trademark("trademark1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProcessOrder getProcessOrderSample2() {
        return new ProcessOrder()
            .id(2L)
            .processOrder("processOrder2")
            .recipeGroup("recipeGroup2")
            .recipeGroupDesc("recipeGroupDesc2")
            .productMaterial("productMaterial2")
            .productMaterialDesc("productMaterialDesc2")
            .productBatch("productBatch2")
            .grade("grade2")
            .color("color2")
            .mrpController("mrpController2")
            .trademark("trademark2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProcessOrder getProcessOrderRandomSampleGenerator() {
        return new ProcessOrder()
            .id(longCount.incrementAndGet())
            .processOrder(UUID.randomUUID().toString())
            .recipeGroup(UUID.randomUUID().toString())
            .recipeGroupDesc(UUID.randomUUID().toString())
            .productMaterial(UUID.randomUUID().toString())
            .productMaterialDesc(UUID.randomUUID().toString())
            .productBatch(UUID.randomUUID().toString())
            .grade(UUID.randomUUID().toString())
            .color(UUID.randomUUID().toString())
            .mrpController(UUID.randomUUID().toString())
            .trademark(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

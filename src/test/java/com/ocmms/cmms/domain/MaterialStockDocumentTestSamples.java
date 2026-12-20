package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialStockDocumentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MaterialStockDocument getMaterialStockDocumentSample1() {
        return new MaterialStockDocument().id(1L).kind("kind1").status("status1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static MaterialStockDocument getMaterialStockDocumentSample2() {
        return new MaterialStockDocument().id(2L).kind("kind2").status("status2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static MaterialStockDocument getMaterialStockDocumentRandomSampleGenerator() {
        return new MaterialStockDocument()
            .id(longCount.incrementAndGet())
            .kind(UUID.randomUUID().toString())
            .status(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProcurementInformationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProcurementInformation getProcurementInformationSample1() {
        return new ProcurementInformation()
            .id(1L)
            .requisition("requisition1")
            .purchaseOrder("purchaseOrder1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProcurementInformation getProcurementInformationSample2() {
        return new ProcurementInformation()
            .id(2L)
            .requisition("requisition2")
            .purchaseOrder("purchaseOrder2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProcurementInformation getProcurementInformationRandomSampleGenerator() {
        return new ProcurementInformation()
            .id(longCount.incrementAndGet())
            .requisition(UUID.randomUUID().toString())
            .purchaseOrder(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

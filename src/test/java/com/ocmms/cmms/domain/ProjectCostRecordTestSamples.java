package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectCostRecordTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProjectCostRecord getProjectCostRecordSample1() {
        return new ProjectCostRecord()
            .id(1L)
            .costCode("costCode1")
            .invoiceNumber("invoiceNumber1")
            .vendorName("vendorName1")
            .description("description1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProjectCostRecord getProjectCostRecordSample2() {
        return new ProjectCostRecord()
            .id(2L)
            .costCode("costCode2")
            .invoiceNumber("invoiceNumber2")
            .vendorName("vendorName2")
            .description("description2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProjectCostRecord getProjectCostRecordRandomSampleGenerator() {
        return new ProjectCostRecord()
            .id(longCount.incrementAndGet())
            .costCode(UUID.randomUUID().toString())
            .invoiceNumber(UUID.randomUUID().toString())
            .vendorName(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

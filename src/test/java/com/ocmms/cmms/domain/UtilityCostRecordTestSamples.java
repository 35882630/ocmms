package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class UtilityCostRecordTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static UtilityCostRecord getUtilityCostRecordSample1() {
        return new UtilityCostRecord()
            .id(1L)
            .costRecordCode("costRecordCode1")
            .invoiceNumber("invoiceNumber1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static UtilityCostRecord getUtilityCostRecordSample2() {
        return new UtilityCostRecord()
            .id(2L)
            .costRecordCode("costRecordCode2")
            .invoiceNumber("invoiceNumber2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static UtilityCostRecord getUtilityCostRecordRandomSampleGenerator() {
        return new UtilityCostRecord()
            .id(longCount.incrementAndGet())
            .costRecordCode(UUID.randomUUID().toString())
            .invoiceNumber(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

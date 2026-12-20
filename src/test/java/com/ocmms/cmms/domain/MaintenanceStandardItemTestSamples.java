package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MaintenanceStandardItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MaintenanceStandardItem getMaintenanceStandardItemSample1() {
        return new MaintenanceStandardItem()
            .id(1L)
            .itemCode("itemCode1")
            .sequenceNumber(1)
            .action("action1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaintenanceStandardItem getMaintenanceStandardItemSample2() {
        return new MaintenanceStandardItem()
            .id(2L)
            .itemCode("itemCode2")
            .sequenceNumber(2)
            .action("action2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaintenanceStandardItem getMaintenanceStandardItemRandomSampleGenerator() {
        return new MaintenanceStandardItem()
            .id(longCount.incrementAndGet())
            .itemCode(UUID.randomUUID().toString())
            .sequenceNumber(intCount.incrementAndGet())
            .action(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

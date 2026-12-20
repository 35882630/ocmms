package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MaintenanceExecutionItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MaintenanceExecutionItem getMaintenanceExecutionItemSample1() {
        return new MaintenanceExecutionItem()
            .id(1L)
            .sequenceNumber(1)
            .itemName("itemName1")
            .measuredText("measuredText1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaintenanceExecutionItem getMaintenanceExecutionItemSample2() {
        return new MaintenanceExecutionItem()
            .id(2L)
            .sequenceNumber(2)
            .itemName("itemName2")
            .measuredText("measuredText2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaintenanceExecutionItem getMaintenanceExecutionItemRandomSampleGenerator() {
        return new MaintenanceExecutionItem()
            .id(longCount.incrementAndGet())
            .sequenceNumber(intCount.incrementAndGet())
            .itemName(UUID.randomUUID().toString())
            .measuredText(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

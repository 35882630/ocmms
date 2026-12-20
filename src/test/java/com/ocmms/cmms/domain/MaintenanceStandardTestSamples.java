package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MaintenanceStandardTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MaintenanceStandard getMaintenanceStandardSample1() {
        return new MaintenanceStandard()
            .id(1L)
            .standardCode("standardCode1")
            .name("name1")
            .version(1)
            .intervalValue(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaintenanceStandard getMaintenanceStandardSample2() {
        return new MaintenanceStandard()
            .id(2L)
            .standardCode("standardCode2")
            .name("name2")
            .version(2)
            .intervalValue(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaintenanceStandard getMaintenanceStandardRandomSampleGenerator() {
        return new MaintenanceStandard()
            .id(longCount.incrementAndGet())
            .standardCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .version(intCount.incrementAndGet())
            .intervalValue(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class EquipmentMaintenancePlanTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static EquipmentMaintenancePlan getEquipmentMaintenancePlanSample1() {
        return new EquipmentMaintenancePlan()
            .id(1L)
            .planCode("planCode1")
            .title("title1")
            .recurrenceValue(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static EquipmentMaintenancePlan getEquipmentMaintenancePlanSample2() {
        return new EquipmentMaintenancePlan()
            .id(2L)
            .planCode("planCode2")
            .title("title2")
            .recurrenceValue(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static EquipmentMaintenancePlan getEquipmentMaintenancePlanRandomSampleGenerator() {
        return new EquipmentMaintenancePlan()
            .id(longCount.incrementAndGet())
            .planCode(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .recurrenceValue(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

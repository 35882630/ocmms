package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SpecialEquipmentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static SpecialEquipment getSpecialEquipmentSample1() {
        return new SpecialEquipment()
            .id(1L)
            .buildUnitName("buildUnitName1")
            .buildUnitUnitCode("buildUnitUnitCode1")
            .unitName("unitName1")
            .desUseDate(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static SpecialEquipment getSpecialEquipmentSample2() {
        return new SpecialEquipment()
            .id(2L)
            .buildUnitName("buildUnitName2")
            .buildUnitUnitCode("buildUnitUnitCode2")
            .unitName("unitName2")
            .desUseDate(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static SpecialEquipment getSpecialEquipmentRandomSampleGenerator() {
        return new SpecialEquipment()
            .id(longCount.incrementAndGet())
            .buildUnitName(UUID.randomUUID().toString())
            .buildUnitUnitCode(UUID.randomUUID().toString())
            .unitName(UUID.randomUUID().toString())
            .desUseDate(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

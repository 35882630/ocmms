package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WorkShiftTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static WorkShift getWorkShiftSample1() {
        return new WorkShift()
            .id(1L)
            .shiftCode("shiftCode1")
            .name("name1")
            .breakMinutes(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static WorkShift getWorkShiftSample2() {
        return new WorkShift()
            .id(2L)
            .shiftCode("shiftCode2")
            .name("name2")
            .breakMinutes(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static WorkShift getWorkShiftRandomSampleGenerator() {
        return new WorkShift()
            .id(longCount.incrementAndGet())
            .shiftCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .breakMinutes(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

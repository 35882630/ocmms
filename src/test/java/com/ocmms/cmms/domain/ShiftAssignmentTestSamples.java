package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ShiftAssignmentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ShiftAssignment getShiftAssignmentSample1() {
        return new ShiftAssignment()
            .id(1L)
            .assignmentCode("assignmentCode1")
            .assignmentRole("assignmentRole1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ShiftAssignment getShiftAssignmentSample2() {
        return new ShiftAssignment()
            .id(2L)
            .assignmentCode("assignmentCode2")
            .assignmentRole("assignmentRole2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ShiftAssignment getShiftAssignmentRandomSampleGenerator() {
        return new ShiftAssignment()
            .id(longCount.incrementAndGet())
            .assignmentCode(UUID.randomUUID().toString())
            .assignmentRole(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

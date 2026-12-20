package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class AttendanceRecordTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static AttendanceRecord getAttendanceRecordSample1() {
        return new AttendanceRecord()
            .id(1L)
            .recordCode("recordCode1")
            .breakMinutes(1)
            .workedMinutes(1)
            .overtimeMinutes(1)
            .lateMinutes(1)
            .earlyLeaveMinutes(1)
            .correctionReason("correctionReason1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static AttendanceRecord getAttendanceRecordSample2() {
        return new AttendanceRecord()
            .id(2L)
            .recordCode("recordCode2")
            .breakMinutes(2)
            .workedMinutes(2)
            .overtimeMinutes(2)
            .lateMinutes(2)
            .earlyLeaveMinutes(2)
            .correctionReason("correctionReason2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static AttendanceRecord getAttendanceRecordRandomSampleGenerator() {
        return new AttendanceRecord()
            .id(longCount.incrementAndGet())
            .recordCode(UUID.randomUUID().toString())
            .breakMinutes(intCount.incrementAndGet())
            .workedMinutes(intCount.incrementAndGet())
            .overtimeMinutes(intCount.incrementAndGet())
            .lateMinutes(intCount.incrementAndGet())
            .earlyLeaveMinutes(intCount.incrementAndGet())
            .correctionReason(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProcessAlarmChangeLogTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProcessAlarmChangeLog getProcessAlarmChangeLogSample1() {
        return new ProcessAlarmChangeLog()
            .id(1L)
            .changedAttribute("changedAttribute1")
            .beforeValue("beforeValue1")
            .newValue("newValue1")
            .changeReason("changeReason1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProcessAlarmChangeLog getProcessAlarmChangeLogSample2() {
        return new ProcessAlarmChangeLog()
            .id(2L)
            .changedAttribute("changedAttribute2")
            .beforeValue("beforeValue2")
            .newValue("newValue2")
            .changeReason("changeReason2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProcessAlarmChangeLog getProcessAlarmChangeLogRandomSampleGenerator() {
        return new ProcessAlarmChangeLog()
            .id(longCount.incrementAndGet())
            .changedAttribute(UUID.randomUUID().toString())
            .beforeValue(UUID.randomUUID().toString())
            .newValue(UUID.randomUUID().toString())
            .changeReason(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

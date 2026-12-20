package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProcessAlarmDefinitionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProcessAlarmDefinition getProcessAlarmDefinitionSample1() {
        return new ProcessAlarmDefinition()
            .id(1L)
            .description("description1")
            .alarmGroup("alarmGroup1")
            .alarmMessage("alarmMessage1")
            .interlockAction("interlockAction1")
            .recommendAction("recommendAction1")
            .memo("memo1")
            .alarmAction("alarmAction1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProcessAlarmDefinition getProcessAlarmDefinitionSample2() {
        return new ProcessAlarmDefinition()
            .id(2L)
            .description("description2")
            .alarmGroup("alarmGroup2")
            .alarmMessage("alarmMessage2")
            .interlockAction("interlockAction2")
            .recommendAction("recommendAction2")
            .memo("memo2")
            .alarmAction("alarmAction2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProcessAlarmDefinition getProcessAlarmDefinitionRandomSampleGenerator() {
        return new ProcessAlarmDefinition()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .alarmGroup(UUID.randomUUID().toString())
            .alarmMessage(UUID.randomUUID().toString())
            .interlockAction(UUID.randomUUID().toString())
            .recommendAction(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .alarmAction(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MaintenanceConditionRuleTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MaintenanceConditionRule getMaintenanceConditionRuleSample1() {
        return new MaintenanceConditionRule()
            .id(1L)
            .ruleCode("ruleCode1")
            .name("name1")
            .monitoredParameter("monitoredParameter1")
            .persistenceMinutes(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MaintenanceConditionRule getMaintenanceConditionRuleSample2() {
        return new MaintenanceConditionRule()
            .id(2L)
            .ruleCode("ruleCode2")
            .name("name2")
            .monitoredParameter("monitoredParameter2")
            .persistenceMinutes(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MaintenanceConditionRule getMaintenanceConditionRuleRandomSampleGenerator() {
        return new MaintenanceConditionRule()
            .id(longCount.incrementAndGet())
            .ruleCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .monitoredParameter(UUID.randomUUID().toString())
            .persistenceMinutes(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

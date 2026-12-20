package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LiftingWorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LiftingWorkPermit getLiftingWorkPermitSample1() {
        return new LiftingWorkPermit()
            .id(1L)
            .liftingPlanNumber("liftingPlanNumber1")
            .loadDescription("loadDescription1")
            .liftingEquipment("liftingEquipment1")
            .signalPersonName("signalPersonName1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LiftingWorkPermit getLiftingWorkPermitSample2() {
        return new LiftingWorkPermit()
            .id(2L)
            .liftingPlanNumber("liftingPlanNumber2")
            .loadDescription("loadDescription2")
            .liftingEquipment("liftingEquipment2")
            .signalPersonName("signalPersonName2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LiftingWorkPermit getLiftingWorkPermitRandomSampleGenerator() {
        return new LiftingWorkPermit()
            .id(longCount.incrementAndGet())
            .liftingPlanNumber(UUID.randomUUID().toString())
            .loadDescription(UUID.randomUUID().toString())
            .liftingEquipment(UUID.randomUUID().toString())
            .signalPersonName(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

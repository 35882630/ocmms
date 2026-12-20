package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ElectricalWorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ElectricalWorkPermit getElectricalWorkPermitSample1() {
        return new ElectricalWorkPermit()
            .id(1L)
            .equipmentOrCircuit("equipmentOrCircuit1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ElectricalWorkPermit getElectricalWorkPermitSample2() {
        return new ElectricalWorkPermit()
            .id(2L)
            .equipmentOrCircuit("equipmentOrCircuit2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ElectricalWorkPermit getElectricalWorkPermitRandomSampleGenerator() {
        return new ElectricalWorkPermit()
            .id(longCount.incrementAndGet())
            .equipmentOrCircuit(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

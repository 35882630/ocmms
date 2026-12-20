package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectResourceAllocationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProjectResourceAllocation getProjectResourceAllocationSample1() {
        return new ProjectResourceAllocation()
            .id(1L)
            .allocationCode("allocationCode1")
            .resourceName("resourceName1")
            .unit("unit1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProjectResourceAllocation getProjectResourceAllocationSample2() {
        return new ProjectResourceAllocation()
            .id(2L)
            .allocationCode("allocationCode2")
            .resourceName("resourceName2")
            .unit("unit2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProjectResourceAllocation getProjectResourceAllocationRandomSampleGenerator() {
        return new ProjectResourceAllocation()
            .id(longCount.incrementAndGet())
            .allocationCode(UUID.randomUUID().toString())
            .resourceName(UUID.randomUUID().toString())
            .unit(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

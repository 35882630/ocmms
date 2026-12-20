package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Project getProjectSample1() {
        return new Project().id(1L).projectCode("projectCode1").name("name1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static Project getProjectSample2() {
        return new Project().id(2L).projectCode("projectCode2").name("name2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static Project getProjectRandomSampleGenerator() {
        return new Project()
            .id(longCount.incrementAndGet())
            .projectCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

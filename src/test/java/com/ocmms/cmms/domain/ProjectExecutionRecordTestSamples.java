package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectExecutionRecordTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProjectExecutionRecord getProjectExecutionRecordSample1() {
        return new ProjectExecutionRecord().id(1L);
    }

    public static ProjectExecutionRecord getProjectExecutionRecordSample2() {
        return new ProjectExecutionRecord().id(2L);
    }

    public static ProjectExecutionRecord getProjectExecutionRecordRandomSampleGenerator() {
        return new ProjectExecutionRecord().id(longCount.incrementAndGet());
    }
}

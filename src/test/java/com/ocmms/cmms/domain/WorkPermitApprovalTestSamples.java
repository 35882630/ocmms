package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WorkPermitApprovalTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static WorkPermitApproval getWorkPermitApprovalSample1() {
        return new WorkPermitApproval().id(1L).stepNumber(1).comment("comment1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static WorkPermitApproval getWorkPermitApprovalSample2() {
        return new WorkPermitApproval().id(2L).stepNumber(2).comment("comment2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static WorkPermitApproval getWorkPermitApprovalRandomSampleGenerator() {
        return new WorkPermitApproval()
            .id(longCount.incrementAndGet())
            .stepNumber(intCount.incrementAndGet())
            .comment(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LeaveRequestTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LeaveRequest getLeaveRequestSample1() {
        return new LeaveRequest()
            .id(1L)
            .requestCode("requestCode1")
            .description("description1")
            .attachments("attachments1")
            .decisionComment("decisionComment1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LeaveRequest getLeaveRequestSample2() {
        return new LeaveRequest()
            .id(2L)
            .requestCode("requestCode2")
            .description("description2")
            .attachments("attachments2")
            .decisionComment("decisionComment2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LeaveRequest getLeaveRequestRandomSampleGenerator() {
        return new LeaveRequest()
            .id(longCount.incrementAndGet())
            .requestCode(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .attachments(UUID.randomUUID().toString())
            .decisionComment(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

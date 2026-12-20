package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class RewardRecognitionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static RewardRecognition getRewardRecognitionSample1() {
        return new RewardRecognition()
            .id(1L)
            .description("description1")
            .department("department1")
            .avatar("avatar1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static RewardRecognition getRewardRecognitionSample2() {
        return new RewardRecognition()
            .id(2L)
            .description("description2")
            .department("department2")
            .avatar("avatar2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static RewardRecognition getRewardRecognitionRandomSampleGenerator() {
        return new RewardRecognition()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .department(UUID.randomUUID().toString())
            .avatar(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ArtemisConfigurationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ArtemisConfiguration getArtemisConfigurationSample1() {
        return new ArtemisConfiguration()
            .id(1L)
            .path("path1")
            .host("host1")
            .appKey("appKey1")
            .appSecret("appSecret1")
            .pageSize("pageSize1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ArtemisConfiguration getArtemisConfigurationSample2() {
        return new ArtemisConfiguration()
            .id(2L)
            .path("path2")
            .host("host2")
            .appKey("appKey2")
            .appSecret("appSecret2")
            .pageSize("pageSize2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ArtemisConfiguration getArtemisConfigurationRandomSampleGenerator() {
        return new ArtemisConfiguration()
            .id(longCount.incrementAndGet())
            .path(UUID.randomUUID().toString())
            .host(UUID.randomUUID().toString())
            .appKey(UUID.randomUUID().toString())
            .appSecret(UUID.randomUUID().toString())
            .pageSize(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

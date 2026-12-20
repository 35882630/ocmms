package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class OnSiteHeadCountTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static OnSiteHeadCount getOnSiteHeadCountSample1() {
        return new OnSiteHeadCount()
            .id(1L)
            .orgIndexCode("orgIndexCode1")
            .orgGroupName("orgGroupName1")
            .orgName("orgName1")
            .orgCount(1)
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OnSiteHeadCount getOnSiteHeadCountSample2() {
        return new OnSiteHeadCount()
            .id(2L)
            .orgIndexCode("orgIndexCode2")
            .orgGroupName("orgGroupName2")
            .orgName("orgName2")
            .orgCount(2)
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OnSiteHeadCount getOnSiteHeadCountRandomSampleGenerator() {
        return new OnSiteHeadCount()
            .id(longCount.incrementAndGet())
            .orgIndexCode(UUID.randomUUID().toString())
            .orgGroupName(UUID.randomUUID().toString())
            .orgName(UUID.randomUUID().toString())
            .orgCount(intCount.incrementAndGet())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

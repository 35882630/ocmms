package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class RfidTagTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static RfidTag getRfidTagSample1() {
        return new RfidTag()
            .id(1L)
            .tagUid("tagUid1")
            .tid("tid1")
            .goodsCode("goodsCode1")
            .goodsName("goodsName1")
            .lastSignalStrength(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static RfidTag getRfidTagSample2() {
        return new RfidTag()
            .id(2L)
            .tagUid("tagUid2")
            .tid("tid2")
            .goodsCode("goodsCode2")
            .goodsName("goodsName2")
            .lastSignalStrength(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static RfidTag getRfidTagRandomSampleGenerator() {
        return new RfidTag()
            .id(longCount.incrementAndGet())
            .tagUid(UUID.randomUUID().toString())
            .tid(UUID.randomUUID().toString())
            .goodsCode(UUID.randomUUID().toString())
            .goodsName(UUID.randomUUID().toString())
            .lastSignalStrength(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

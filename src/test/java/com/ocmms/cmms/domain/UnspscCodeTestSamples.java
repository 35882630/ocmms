package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class UnspscCodeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static UnspscCode getUnspscCodeSample1() {
        return new UnspscCode()
            .id(1L)
            .code("code1")
            .chineseDescription("chineseDescription1")
            .englishDescription("englishDescription1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static UnspscCode getUnspscCodeSample2() {
        return new UnspscCode()
            .id(2L)
            .code("code2")
            .chineseDescription("chineseDescription2")
            .englishDescription("englishDescription2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static UnspscCode getUnspscCodeRandomSampleGenerator() {
        return new UnspscCode()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .chineseDescription(UUID.randomUUID().toString())
            .englishDescription(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

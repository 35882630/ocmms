package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DocumentChangeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static DocumentChange getDocumentChangeSample1() {
        return new DocumentChange()
            .id(1L)
            .summary("summary1")
            .changedFields("changedFields1")
            .previousTitle("previousTitle1")
            .currentTitle("currentTitle1")
            .previousParentCode("previousParentCode1")
            .currentParentCode("currentParentCode1")
            .previousVersionNumber(1)
            .currentVersionNumber(1)
            .previousContentHash("previousContentHash1")
            .currentContentHash("currentContentHash1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static DocumentChange getDocumentChangeSample2() {
        return new DocumentChange()
            .id(2L)
            .summary("summary2")
            .changedFields("changedFields2")
            .previousTitle("previousTitle2")
            .currentTitle("currentTitle2")
            .previousParentCode("previousParentCode2")
            .currentParentCode("currentParentCode2")
            .previousVersionNumber(2)
            .currentVersionNumber(2)
            .previousContentHash("previousContentHash2")
            .currentContentHash("currentContentHash2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static DocumentChange getDocumentChangeRandomSampleGenerator() {
        return new DocumentChange()
            .id(longCount.incrementAndGet())
            .summary(UUID.randomUUID().toString())
            .changedFields(UUID.randomUUID().toString())
            .previousTitle(UUID.randomUUID().toString())
            .currentTitle(UUID.randomUUID().toString())
            .previousParentCode(UUID.randomUUID().toString())
            .currentParentCode(UUID.randomUUID().toString())
            .previousVersionNumber(intCount.incrementAndGet())
            .currentVersionNumber(intCount.incrementAndGet())
            .previousContentHash(UUID.randomUUID().toString())
            .currentContentHash(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

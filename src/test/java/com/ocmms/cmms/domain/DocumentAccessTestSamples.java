package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DocumentAccessTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static DocumentAccess getDocumentAccessSample1() {
        return new DocumentAccess().id(1L).createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static DocumentAccess getDocumentAccessSample2() {
        return new DocumentAccess().id(2L).createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static DocumentAccess getDocumentAccessRandomSampleGenerator() {
        return new DocumentAccess()
            .id(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

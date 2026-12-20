package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DocumentVersionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static DocumentVersion getDocumentVersionSample1() {
        return new DocumentVersion()
            .id(1L)
            .versionNumber(1)
            .versionLabel("versionLabel1")
            .previousVersionNumber(1)
            .originalFileName("originalFileName1")
            .storageKey("storageKey1")
            .contentType("contentType1")
            .sizeBytes(1L)
            .sha256("sha2561")
            .changeSummary("changeSummary1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static DocumentVersion getDocumentVersionSample2() {
        return new DocumentVersion()
            .id(2L)
            .versionNumber(2)
            .versionLabel("versionLabel2")
            .previousVersionNumber(2)
            .originalFileName("originalFileName2")
            .storageKey("storageKey2")
            .contentType("contentType2")
            .sizeBytes(2L)
            .sha256("sha2562")
            .changeSummary("changeSummary2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static DocumentVersion getDocumentVersionRandomSampleGenerator() {
        return new DocumentVersion()
            .id(longCount.incrementAndGet())
            .versionNumber(intCount.incrementAndGet())
            .versionLabel(UUID.randomUUID().toString())
            .previousVersionNumber(intCount.incrementAndGet())
            .originalFileName(UUID.randomUUID().toString())
            .storageKey(UUID.randomUUID().toString())
            .contentType(UUID.randomUUID().toString())
            .sizeBytes(longCount.incrementAndGet())
            .sha256(UUID.randomUUID().toString())
            .changeSummary(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

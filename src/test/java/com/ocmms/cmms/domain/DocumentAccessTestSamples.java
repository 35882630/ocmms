package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class DocumentAccessTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static DocumentAccess getDocumentAccessSample1() {
        return new DocumentAccess().id(1L);
    }

    public static DocumentAccess getDocumentAccessSample2() {
        return new DocumentAccess().id(2L);
    }

    public static DocumentAccess getDocumentAccessRandomSampleGenerator() {
        return new DocumentAccess().id(longCount.incrementAndGet());
    }
}

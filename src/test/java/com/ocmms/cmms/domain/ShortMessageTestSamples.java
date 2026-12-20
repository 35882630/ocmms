package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ShortMessageTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ShortMessage getShortMessageSample1() {
        return new ShortMessage().id(1L).message("message1").memo("memo1").createdBy("createdBy1").lastModifiedBy("lastModifiedBy1");
    }

    public static ShortMessage getShortMessageSample2() {
        return new ShortMessage().id(2L).message("message2").memo("memo2").createdBy("createdBy2").lastModifiedBy("lastModifiedBy2");
    }

    public static ShortMessage getShortMessageRandomSampleGenerator() {
        return new ShortMessage()
            .id(longCount.incrementAndGet())
            .message(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

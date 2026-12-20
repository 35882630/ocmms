package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LanguageTranslationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LanguageTranslation getLanguageTranslationSample1() {
        return new LanguageTranslation()
            .id(1L)
            .ket("ket1")
            .key("key1")
            .zh("zh1")
            .en("en1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LanguageTranslation getLanguageTranslationSample2() {
        return new LanguageTranslation()
            .id(2L)
            .ket("ket2")
            .key("key2")
            .zh("zh2")
            .en("en2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LanguageTranslation getLanguageTranslationRandomSampleGenerator() {
        return new LanguageTranslation()
            .id(longCount.incrementAndGet())
            .ket(UUID.randomUUID().toString())
            .key(UUID.randomUUID().toString())
            .zh(UUID.randomUUID().toString())
            .en(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

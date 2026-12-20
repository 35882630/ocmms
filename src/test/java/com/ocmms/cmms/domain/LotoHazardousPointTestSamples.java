package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LotoHazardousPointTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LotoHazardousPoint getLotoHazardousPointSample1() {
        return new LotoHazardousPoint()
            .id(1L)
            .location("location1")
            .method("method1")
            .note("note1")
            .pointTag("pointTag1")
            .verification("verification1")
            .energyDimension("energyDimension1")
            .energyRelease("energyRelease1")
            .version(1L)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LotoHazardousPoint getLotoHazardousPointSample2() {
        return new LotoHazardousPoint()
            .id(2L)
            .location("location2")
            .method("method2")
            .note("note2")
            .pointTag("pointTag2")
            .verification("verification2")
            .energyDimension("energyDimension2")
            .energyRelease("energyRelease2")
            .version(2L)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LotoHazardousPoint getLotoHazardousPointRandomSampleGenerator() {
        return new LotoHazardousPoint()
            .id(longCount.incrementAndGet())
            .location(UUID.randomUUID().toString())
            .method(UUID.randomUUID().toString())
            .note(UUID.randomUUID().toString())
            .pointTag(UUID.randomUUID().toString())
            .verification(UUID.randomUUID().toString())
            .energyDimension(UUID.randomUUID().toString())
            .energyRelease(UUID.randomUUID().toString())
            .version(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

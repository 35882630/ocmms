package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class OtTagConfigurationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static OtTagConfiguration getOtTagConfigurationSample1() {
        return new OtTagConfiguration()
            .id(1L)
            .tagName("tagName1")
            .tagAddress("tagAddress1")
            .unit("unit1")
            .gain(1)
            .quantity(1)
            .valueRange("valueRange1")
            .description("description1")
            .singleValue("singleValue1")
            .capacity("capacity1")
            .dataType("dataType1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OtTagConfiguration getOtTagConfigurationSample2() {
        return new OtTagConfiguration()
            .id(2L)
            .tagName("tagName2")
            .tagAddress("tagAddress2")
            .unit("unit2")
            .gain(2)
            .quantity(2)
            .valueRange("valueRange2")
            .description("description2")
            .singleValue("singleValue2")
            .capacity("capacity2")
            .dataType("dataType2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OtTagConfiguration getOtTagConfigurationRandomSampleGenerator() {
        return new OtTagConfiguration()
            .id(longCount.incrementAndGet())
            .tagName(UUID.randomUUID().toString())
            .tagAddress(UUID.randomUUID().toString())
            .unit(UUID.randomUUID().toString())
            .gain(intCount.incrementAndGet())
            .quantity(intCount.incrementAndGet())
            .valueRange(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .singleValue(UUID.randomUUID().toString())
            .capacity(UUID.randomUUID().toString())
            .dataType(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

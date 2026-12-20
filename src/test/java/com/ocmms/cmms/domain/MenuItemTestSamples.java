package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MenuItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static MenuItem getMenuItemSample1() {
        return new MenuItem()
            .id(1L)
            .path("path1")
            .labelKey("labelKey1")
            .authorities("authorities1")
            .displayOrder(1)
            .code("code1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MenuItem getMenuItemSample2() {
        return new MenuItem()
            .id(2L)
            .path("path2")
            .labelKey("labelKey2")
            .authorities("authorities2")
            .displayOrder(2)
            .code("code2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MenuItem getMenuItemRandomSampleGenerator() {
        return new MenuItem()
            .id(longCount.incrementAndGet())
            .path(UUID.randomUUID().toString())
            .labelKey(UUID.randomUUID().toString())
            .authorities(UUID.randomUUID().toString())
            .displayOrder(intCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

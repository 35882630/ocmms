package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DashboardCarouselTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static DashboardCarousel getDashboardCarouselSample1() {
        return new DashboardCarousel()
            .id(1L)
            .intervalSeconds(1)
            .itemOrder(1)
            .route("route1")
            .cronExpression("cronExpression1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static DashboardCarousel getDashboardCarouselSample2() {
        return new DashboardCarousel()
            .id(2L)
            .intervalSeconds(2)
            .itemOrder(2)
            .route("route2")
            .cronExpression("cronExpression2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static DashboardCarousel getDashboardCarouselRandomSampleGenerator() {
        return new DashboardCarousel()
            .id(longCount.incrementAndGet())
            .intervalSeconds(intCount.incrementAndGet())
            .itemOrder(intCount.incrementAndGet())
            .route(UUID.randomUUID().toString())
            .cronExpression(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

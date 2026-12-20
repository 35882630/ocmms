package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class VisitorRegistrationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static VisitorRegistration getVisitorRegistrationSample1() {
        return new VisitorRegistration()
            .id(1L)
            .visitorPhone("visitorPhone1")
            .visitorName("visitorName1")
            .purpose("purpose1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static VisitorRegistration getVisitorRegistrationSample2() {
        return new VisitorRegistration()
            .id(2L)
            .visitorPhone("visitorPhone2")
            .visitorName("visitorName2")
            .purpose("purpose2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static VisitorRegistration getVisitorRegistrationRandomSampleGenerator() {
        return new VisitorRegistration()
            .id(longCount.incrementAndGet())
            .visitorPhone(UUID.randomUUID().toString())
            .visitorName(UUID.randomUUID().toString())
            .purpose(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

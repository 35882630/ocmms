package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OrganizationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Organization getOrganizationSample1() {
        return new Organization()
            .id(1L)
            .code("code1")
            .orgName("orgName1")
            .address("address1")
            .phone("phone1")
            .mail("mail1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static Organization getOrganizationSample2() {
        return new Organization()
            .id(2L)
            .code("code2")
            .orgName("orgName2")
            .address("address2")
            .phone("phone2")
            .mail("mail2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static Organization getOrganizationRandomSampleGenerator() {
        return new Organization()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .orgName(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .mail(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

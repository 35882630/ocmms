package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OrganizationMemberTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static OrganizationMember getOrganizationMemberSample1() {
        return new OrganizationMember()
            .id(1L)
            .department("department1")
            .personnelId("personnelId1")
            .fullName("fullName1")
            .phone("phone1")
            .memo("memo1");
    }

    public static OrganizationMember getOrganizationMemberSample2() {
        return new OrganizationMember()
            .id(2L)
            .department("department2")
            .personnelId("personnelId2")
            .fullName("fullName2")
            .phone("phone2")
            .memo("memo2");
    }

    public static OrganizationMember getOrganizationMemberRandomSampleGenerator() {
        return new OrganizationMember()
            .id(longCount.incrementAndGet())
            .department(UUID.randomUUID().toString())
            .personnelId(UUID.randomUUID().toString())
            .fullName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString());
    }
}

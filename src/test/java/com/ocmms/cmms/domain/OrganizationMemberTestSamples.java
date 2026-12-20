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
            .personId("personId1")
            .department("department1")
            .fullName("fullName1")
            .phone("phone1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OrganizationMember getOrganizationMemberSample2() {
        return new OrganizationMember()
            .id(2L)
            .personId("personId2")
            .department("department2")
            .fullName("fullName2")
            .phone("phone2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OrganizationMember getOrganizationMemberRandomSampleGenerator() {
        return new OrganizationMember()
            .id(longCount.incrementAndGet())
            .personId(UUID.randomUUID().toString())
            .department(UUID.randomUUID().toString())
            .fullName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

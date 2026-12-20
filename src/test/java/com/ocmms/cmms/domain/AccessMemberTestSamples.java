package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AccessMemberTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static AccessMember getAccessMemberSample1() {
        return new AccessMember()
            .id(1L)
            .orgIndexCode("orgIndexCode1")
            .orgName("orgName1")
            .personId("personId1")
            .personName("personName1")
            .inAndOutType("inAndOutType1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static AccessMember getAccessMemberSample2() {
        return new AccessMember()
            .id(2L)
            .orgIndexCode("orgIndexCode2")
            .orgName("orgName2")
            .personId("personId2")
            .personName("personName2")
            .inAndOutType("inAndOutType2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static AccessMember getAccessMemberRandomSampleGenerator() {
        return new AccessMember()
            .id(longCount.incrementAndGet())
            .orgIndexCode(UUID.randomUUID().toString())
            .orgName(UUID.randomUUID().toString())
            .personId(UUID.randomUUID().toString())
            .personName(UUID.randomUUID().toString())
            .inAndOutType(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

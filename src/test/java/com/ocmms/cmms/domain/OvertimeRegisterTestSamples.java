package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OvertimeRegisterTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static OvertimeRegister getOvertimeRegisterSample1() {
        return new OvertimeRegister()
            .id(1L)
            .requestCode("requestCode1")
            .description("description1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static OvertimeRegister getOvertimeRegisterSample2() {
        return new OvertimeRegister()
            .id(2L)
            .requestCode("requestCode2")
            .description("description2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static OvertimeRegister getOvertimeRegisterRandomSampleGenerator() {
        return new OvertimeRegister()
            .id(longCount.incrementAndGet())
            .requestCode(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

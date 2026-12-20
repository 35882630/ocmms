package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LotoGeneralInformationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LotoGeneralInformation getLotoGeneralInformationSample1() {
        return new LotoGeneralInformation()
            .id(1L)
            .logoUrl("logoUrl1")
            .preparation("preparation1")
            .restorationEnergySource("restorationEnergySource1")
            .safetyReminder("safetyReminder1")
            .shutdown("shutdown1")
            .title("title1")
            .execution("execution1")
            .pointReminder("pointReminder1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LotoGeneralInformation getLotoGeneralInformationSample2() {
        return new LotoGeneralInformation()
            .id(2L)
            .logoUrl("logoUrl2")
            .preparation("preparation2")
            .restorationEnergySource("restorationEnergySource2")
            .safetyReminder("safetyReminder2")
            .shutdown("shutdown2")
            .title("title2")
            .execution("execution2")
            .pointReminder("pointReminder2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LotoGeneralInformation getLotoGeneralInformationRandomSampleGenerator() {
        return new LotoGeneralInformation()
            .id(longCount.incrementAndGet())
            .logoUrl(UUID.randomUUID().toString())
            .preparation(UUID.randomUUID().toString())
            .restorationEnergySource(UUID.randomUUID().toString())
            .safetyReminder(UUID.randomUUID().toString())
            .shutdown(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .execution(UUID.randomUUID().toString())
            .pointReminder(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

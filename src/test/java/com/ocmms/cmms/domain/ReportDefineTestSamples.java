package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ReportDefineTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ReportDefine getReportDefineSample1() {
        return new ReportDefine()
            .id(1L)
            .name("name1")
            .parameters("parameters1")
            .title("title1")
            .entityName("entityName1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ReportDefine getReportDefineSample2() {
        return new ReportDefine()
            .id(2L)
            .name("name2")
            .parameters("parameters2")
            .title("title2")
            .entityName("entityName2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ReportDefine getReportDefineRandomSampleGenerator() {
        return new ReportDefine()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .parameters(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .entityName(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

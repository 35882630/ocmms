package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ReportTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ReportTemplate getReportTemplateSample1() {
        return new ReportTemplate()
            .id(1L)
            .entityName("entityName1")
            .description("description1")
            .parameters("parameters1")
            .sqlQuery("sqlQuery1")
            .reportTemplate("reportTemplate1")
            .title("title1")
            .subReport("subReport1")
            .subReportEntityName("subReportEntityName1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ReportTemplate getReportTemplateSample2() {
        return new ReportTemplate()
            .id(2L)
            .entityName("entityName2")
            .description("description2")
            .parameters("parameters2")
            .sqlQuery("sqlQuery2")
            .reportTemplate("reportTemplate2")
            .title("title2")
            .subReport("subReport2")
            .subReportEntityName("subReportEntityName2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ReportTemplate getReportTemplateRandomSampleGenerator() {
        return new ReportTemplate()
            .id(longCount.incrementAndGet())
            .entityName(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .parameters(UUID.randomUUID().toString())
            .sqlQuery(UUID.randomUUID().toString())
            .reportTemplate(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .subReport(UUID.randomUUID().toString())
            .subReportEntityName(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

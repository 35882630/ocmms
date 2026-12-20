package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProductLabelTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ProductLabelTemplate getProductLabelTemplateSample1() {
        return new ProductLabelTemplate()
            .id(1L)
            .labelTextFirstLine("labelTextFirstLine1")
            .labelTextSecondLine("labelTextSecondLine1")
            .labelBarcodeText("labelBarcodeText1")
            .labelDesc("labelDesc1")
            .code("code1")
            .memo("memo1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static ProductLabelTemplate getProductLabelTemplateSample2() {
        return new ProductLabelTemplate()
            .id(2L)
            .labelTextFirstLine("labelTextFirstLine2")
            .labelTextSecondLine("labelTextSecondLine2")
            .labelBarcodeText("labelBarcodeText2")
            .labelDesc("labelDesc2")
            .code("code2")
            .memo("memo2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static ProductLabelTemplate getProductLabelTemplateRandomSampleGenerator() {
        return new ProductLabelTemplate()
            .id(longCount.incrementAndGet())
            .labelTextFirstLine(UUID.randomUUID().toString())
            .labelTextSecondLine(UUID.randomUUID().toString())
            .labelBarcodeText(UUID.randomUUID().toString())
            .labelDesc(UUID.randomUUID().toString())
            .code(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

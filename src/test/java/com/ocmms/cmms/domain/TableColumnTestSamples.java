package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TableColumnTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static TableColumn getTableColumnSample1() {
        return new TableColumn()
            .id(1L)
            .entityRoute("entityRoute1")
            .tableName("tableName1")
            .fieldName("fieldName1")
            .displayField("displayField1")
            .sortField("sortField1")
            .labelKey("labelKey1")
            .width(1)
            .displayOrder(1)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static TableColumn getTableColumnSample2() {
        return new TableColumn()
            .id(2L)
            .entityRoute("entityRoute2")
            .tableName("tableName2")
            .fieldName("fieldName2")
            .displayField("displayField2")
            .sortField("sortField2")
            .labelKey("labelKey2")
            .width(2)
            .displayOrder(2)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static TableColumn getTableColumnRandomSampleGenerator() {
        return new TableColumn()
            .id(longCount.incrementAndGet())
            .entityRoute(UUID.randomUUID().toString())
            .tableName(UUID.randomUUID().toString())
            .fieldName(UUID.randomUUID().toString())
            .displayField(UUID.randomUUID().toString())
            .sortField(UUID.randomUUID().toString())
            .labelKey(UUID.randomUUID().toString())
            .width(intCount.incrementAndGet())
            .displayOrder(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

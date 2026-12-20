package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DashboardSubTopicTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static DashboardSubTopic getDashboardSubTopicSample1() {
        return new DashboardSubTopic()
            .id(1L)
            .department("department1")
            .title("title1")
            .subTopic("subTopic1")
            .description("description1")
            .sequence(1)
            .periodCount(1)
            .uom("uom1")
            .format("format1")
            .legend("legend1")
            .serviceClass("serviceClass1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static DashboardSubTopic getDashboardSubTopicSample2() {
        return new DashboardSubTopic()
            .id(2L)
            .department("department2")
            .title("title2")
            .subTopic("subTopic2")
            .description("description2")
            .sequence(2)
            .periodCount(2)
            .uom("uom2")
            .format("format2")
            .legend("legend2")
            .serviceClass("serviceClass2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static DashboardSubTopic getDashboardSubTopicRandomSampleGenerator() {
        return new DashboardSubTopic()
            .id(longCount.incrementAndGet())
            .department(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .subTopic(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .sequence(intCount.incrementAndGet())
            .periodCount(intCount.incrementAndGet())
            .uom(UUID.randomUUID().toString())
            .format(UUID.randomUUID().toString())
            .legend(UUID.randomUUID().toString())
            .serviceClass(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

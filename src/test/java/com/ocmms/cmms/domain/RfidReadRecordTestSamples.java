package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class RfidReadRecordTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static RfidReadRecord getRfidReadRecordSample1() {
        return new RfidReadRecord()
            .id(1L)
            .sourceEventId("sourceEventId1")
            .tagUid("tagUid1")
            .antennaNumber(1)
            .signalStrength(1)
            .processingMessage("processingMessage1")
            .locationNameAtRead("locationNameAtRead1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static RfidReadRecord getRfidReadRecordSample2() {
        return new RfidReadRecord()
            .id(2L)
            .sourceEventId("sourceEventId2")
            .tagUid("tagUid2")
            .antennaNumber(2)
            .signalStrength(2)
            .processingMessage("processingMessage2")
            .locationNameAtRead("locationNameAtRead2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static RfidReadRecord getRfidReadRecordRandomSampleGenerator() {
        return new RfidReadRecord()
            .id(longCount.incrementAndGet())
            .sourceEventId(UUID.randomUUID().toString())
            .tagUid(UUID.randomUUID().toString())
            .antennaNumber(intCount.incrementAndGet())
            .signalStrength(intCount.incrementAndGet())
            .processingMessage(UUID.randomUUID().toString())
            .locationNameAtRead(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

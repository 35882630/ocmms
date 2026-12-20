package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LotoLabelInformationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LotoLabelInformation getLotoLabelInformationSample1() {
        return new LotoLabelInformation()
            .id(1L)
            .barContent("barContent1")
            .lotoTag("lotoTag1")
            .note("note1")
            .deviceDescription("deviceDescription1")
            .location("location1")
            .memo("memo1")
            .processComment("processComment1")
            .version(1L)
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static LotoLabelInformation getLotoLabelInformationSample2() {
        return new LotoLabelInformation()
            .id(2L)
            .barContent("barContent2")
            .lotoTag("lotoTag2")
            .note("note2")
            .deviceDescription("deviceDescription2")
            .location("location2")
            .memo("memo2")
            .processComment("processComment2")
            .version(2L)
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static LotoLabelInformation getLotoLabelInformationRandomSampleGenerator() {
        return new LotoLabelInformation()
            .id(longCount.incrementAndGet())
            .barContent(UUID.randomUUID().toString())
            .lotoTag(UUID.randomUUID().toString())
            .note(UUID.randomUUID().toString())
            .deviceDescription(UUID.randomUUID().toString())
            .location(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .processComment(UUID.randomUUID().toString())
            .version(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MailTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MailTemplate getMailTemplateSample1() {
        return new MailTemplate()
            .id(1L)
            .content("content1")
            .title("title1")
            .template("template1")
            .name("name1")
            .recepientAddress("recepientAddress1")
            .copyAddress("copyAddress1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static MailTemplate getMailTemplateSample2() {
        return new MailTemplate()
            .id(2L)
            .content("content2")
            .title("title2")
            .template("template2")
            .name("name2")
            .recepientAddress("recepientAddress2")
            .copyAddress("copyAddress2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static MailTemplate getMailTemplateRandomSampleGenerator() {
        return new MailTemplate()
            .id(longCount.incrementAndGet())
            .content(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .template(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .recepientAddress(UUID.randomUUID().toString())
            .copyAddress(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

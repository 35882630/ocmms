package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class RfidReaderTerminalTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static RfidReaderTerminal getRfidReaderTerminalSample1() {
        return new RfidReaderTerminal()
            .id(1L)
            .terminalCode("terminalCode1")
            .name("name1")
            .manufacturer("manufacturer1")
            .model("model1")
            .serialNumber("serialNumber1")
            .endpointUrl("endpointUrl1")
            .credentialReference("credentialReference1")
            .decoderKey("decoderKey1")
            .configuration("configuration1")
            .antennaCount(1)
            .firmwareVersion("firmwareVersion1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static RfidReaderTerminal getRfidReaderTerminalSample2() {
        return new RfidReaderTerminal()
            .id(2L)
            .terminalCode("terminalCode2")
            .name("name2")
            .manufacturer("manufacturer2")
            .model("model2")
            .serialNumber("serialNumber2")
            .endpointUrl("endpointUrl2")
            .credentialReference("credentialReference2")
            .decoderKey("decoderKey2")
            .configuration("configuration2")
            .antennaCount(2)
            .firmwareVersion("firmwareVersion2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static RfidReaderTerminal getRfidReaderTerminalRandomSampleGenerator() {
        return new RfidReaderTerminal()
            .id(longCount.incrementAndGet())
            .terminalCode(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .manufacturer(UUID.randomUUID().toString())
            .model(UUID.randomUUID().toString())
            .serialNumber(UUID.randomUUID().toString())
            .endpointUrl(UUID.randomUUID().toString())
            .credentialReference(UUID.randomUUID().toString())
            .decoderKey(UUID.randomUUID().toString())
            .configuration(UUID.randomUUID().toString())
            .antennaCount(intCount.incrementAndGet())
            .firmwareVersion(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}

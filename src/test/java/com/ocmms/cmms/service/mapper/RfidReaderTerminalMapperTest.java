package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.RfidReaderTerminalAsserts.*;
import static com.ocmms.cmms.domain.RfidReaderTerminalTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RfidReaderTerminalMapperTest {

    private RfidReaderTerminalMapper rfidReaderTerminalMapper;

    @BeforeEach
    void setUp() {
        rfidReaderTerminalMapper = new RfidReaderTerminalMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRfidReaderTerminalSample1();
        var actual = rfidReaderTerminalMapper.toEntity(rfidReaderTerminalMapper.toDto(expected));
        assertRfidReaderTerminalAllPropertiesEquals(expected, actual);
    }
}

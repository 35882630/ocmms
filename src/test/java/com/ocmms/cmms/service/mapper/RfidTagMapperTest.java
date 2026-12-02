package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.RfidTagAsserts.*;
import static com.ocmms.cmms.domain.RfidTagTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RfidTagMapperTest {

    private RfidTagMapper rfidTagMapper;

    @BeforeEach
    void setUp() {
        rfidTagMapper = new RfidTagMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRfidTagSample1();
        var actual = rfidTagMapper.toEntity(rfidTagMapper.toDto(expected));
        assertRfidTagAllPropertiesEquals(expected, actual);
    }
}

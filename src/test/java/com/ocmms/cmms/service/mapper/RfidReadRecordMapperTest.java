package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.RfidReadRecordAsserts.*;
import static com.ocmms.cmms.domain.RfidReadRecordTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RfidReadRecordMapperTest {

    private RfidReadRecordMapper rfidReadRecordMapper;

    @BeforeEach
    void setUp() {
        rfidReadRecordMapper = new RfidReadRecordMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRfidReadRecordSample1();
        var actual = rfidReadRecordMapper.toEntity(rfidReadRecordMapper.toDto(expected));
        assertRfidReadRecordAllPropertiesEquals(expected, actual);
    }
}

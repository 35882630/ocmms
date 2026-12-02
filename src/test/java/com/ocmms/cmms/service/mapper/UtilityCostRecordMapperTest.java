package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.UtilityCostRecordAsserts.*;
import static com.ocmms.cmms.domain.UtilityCostRecordTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UtilityCostRecordMapperTest {

    private UtilityCostRecordMapper utilityCostRecordMapper;

    @BeforeEach
    void setUp() {
        utilityCostRecordMapper = new UtilityCostRecordMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getUtilityCostRecordSample1();
        var actual = utilityCostRecordMapper.toEntity(utilityCostRecordMapper.toDto(expected));
        assertUtilityCostRecordAllPropertiesEquals(expected, actual);
    }
}

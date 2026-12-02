package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.UtilityMeterAsserts.*;
import static com.ocmms.cmms.domain.UtilityMeterTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UtilityMeterMapperTest {

    private UtilityMeterMapper utilityMeterMapper;

    @BeforeEach
    void setUp() {
        utilityMeterMapper = new UtilityMeterMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getUtilityMeterSample1();
        var actual = utilityMeterMapper.toEntity(utilityMeterMapper.toDto(expected));
        assertUtilityMeterAllPropertiesEquals(expected, actual);
    }
}

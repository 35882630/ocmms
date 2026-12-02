package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarDcArrayAsserts.*;
import static com.ocmms.cmms.domain.SolarDcArrayTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarDcArrayMapperTest {

    private SolarDcArrayMapper solarDcArrayMapper;

    @BeforeEach
    void setUp() {
        solarDcArrayMapper = new SolarDcArrayMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarDcArraySample1();
        var actual = solarDcArrayMapper.toEntity(solarDcArrayMapper.toDto(expected));
        assertSolarDcArrayAllPropertiesEquals(expected, actual);
    }
}

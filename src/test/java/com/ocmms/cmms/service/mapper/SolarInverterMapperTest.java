package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarInverterAsserts.*;
import static com.ocmms.cmms.domain.SolarInverterTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarInverterMapperTest {

    private SolarInverterMapper solarInverterMapper;

    @BeforeEach
    void setUp() {
        solarInverterMapper = new SolarInverterMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarInverterSample1();
        var actual = solarInverterMapper.toEntity(solarInverterMapper.toDto(expected));
        assertSolarInverterAllPropertiesEquals(expected, actual);
    }
}

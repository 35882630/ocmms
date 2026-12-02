package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarPowerStationAsserts.*;
import static com.ocmms.cmms.domain.SolarPowerStationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarPowerStationMapperTest {

    private SolarPowerStationMapper solarPowerStationMapper;

    @BeforeEach
    void setUp() {
        solarPowerStationMapper = new SolarPowerStationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarPowerStationSample1();
        var actual = solarPowerStationMapper.toEntity(solarPowerStationMapper.toDto(expected));
        assertSolarPowerStationAllPropertiesEquals(expected, actual);
    }
}

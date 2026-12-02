package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarInverterRealtimeDataAsserts.*;
import static com.ocmms.cmms.domain.SolarInverterRealtimeDataTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarInverterRealtimeDataMapperTest {

    private SolarInverterRealtimeDataMapper solarInverterRealtimeDataMapper;

    @BeforeEach
    void setUp() {
        solarInverterRealtimeDataMapper = new SolarInverterRealtimeDataMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarInverterRealtimeDataSample1();
        var actual = solarInverterRealtimeDataMapper.toEntity(solarInverterRealtimeDataMapper.toDto(expected));
        assertSolarInverterRealtimeDataAllPropertiesEquals(expected, actual);
    }
}

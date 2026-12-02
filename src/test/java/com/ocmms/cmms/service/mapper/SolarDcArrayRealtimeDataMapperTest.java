package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarDcArrayRealtimeDataAsserts.*;
import static com.ocmms.cmms.domain.SolarDcArrayRealtimeDataTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarDcArrayRealtimeDataMapperTest {

    private SolarDcArrayRealtimeDataMapper solarDcArrayRealtimeDataMapper;

    @BeforeEach
    void setUp() {
        solarDcArrayRealtimeDataMapper = new SolarDcArrayRealtimeDataMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarDcArrayRealtimeDataSample1();
        var actual = solarDcArrayRealtimeDataMapper.toEntity(solarDcArrayRealtimeDataMapper.toDto(expected));
        assertSolarDcArrayRealtimeDataAllPropertiesEquals(expected, actual);
    }
}

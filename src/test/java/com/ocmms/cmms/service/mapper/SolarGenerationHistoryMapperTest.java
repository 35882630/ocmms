package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarGenerationHistoryAsserts.*;
import static com.ocmms.cmms.domain.SolarGenerationHistoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarGenerationHistoryMapperTest {

    private SolarGenerationHistoryMapper solarGenerationHistoryMapper;

    @BeforeEach
    void setUp() {
        solarGenerationHistoryMapper = new SolarGenerationHistoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarGenerationHistorySample1();
        var actual = solarGenerationHistoryMapper.toEntity(solarGenerationHistoryMapper.toDto(expected));
        assertSolarGenerationHistoryAllPropertiesEquals(expected, actual);
    }
}

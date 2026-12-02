package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WaterConsumptionAsserts.*;
import static com.ocmms.cmms.domain.WaterConsumptionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WaterConsumptionMapperTest {

    private WaterConsumptionMapper waterConsumptionMapper;

    @BeforeEach
    void setUp() {
        waterConsumptionMapper = new WaterConsumptionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWaterConsumptionSample1();
        var actual = waterConsumptionMapper.toEntity(waterConsumptionMapper.toDto(expected));
        assertWaterConsumptionAllPropertiesEquals(expected, actual);
    }
}

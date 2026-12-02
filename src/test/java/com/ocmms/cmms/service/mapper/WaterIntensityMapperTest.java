package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WaterIntensityAsserts.*;
import static com.ocmms.cmms.domain.WaterIntensityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WaterIntensityMapperTest {

    private WaterIntensityMapper waterIntensityMapper;

    @BeforeEach
    void setUp() {
        waterIntensityMapper = new WaterIntensityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWaterIntensitySample1();
        var actual = waterIntensityMapper.toEntity(waterIntensityMapper.toDto(expected));
        assertWaterIntensityAllPropertiesEquals(expected, actual);
    }
}

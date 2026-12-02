package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ElectricityIntensityAsserts.*;
import static com.ocmms.cmms.domain.ElectricityIntensityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ElectricityIntensityMapperTest {

    private ElectricityIntensityMapper electricityIntensityMapper;

    @BeforeEach
    void setUp() {
        electricityIntensityMapper = new ElectricityIntensityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getElectricityIntensitySample1();
        var actual = electricityIntensityMapper.toEntity(electricityIntensityMapper.toDto(expected));
        assertElectricityIntensityAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ElectricityConsumptionAsserts.*;
import static com.ocmms.cmms.domain.ElectricityConsumptionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ElectricityConsumptionMapperTest {

    private ElectricityConsumptionMapper electricityConsumptionMapper;

    @BeforeEach
    void setUp() {
        electricityConsumptionMapper = new ElectricityConsumptionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getElectricityConsumptionSample1();
        var actual = electricityConsumptionMapper.toEntity(electricityConsumptionMapper.toDto(expected));
        assertElectricityConsumptionAllPropertiesEquals(expected, actual);
    }
}

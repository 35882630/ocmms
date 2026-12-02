package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.PlantLocationAsserts.*;
import static com.ocmms.cmms.domain.PlantLocationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlantLocationMapperTest {

    private PlantLocationMapper plantLocationMapper;

    @BeforeEach
    void setUp() {
        plantLocationMapper = new PlantLocationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPlantLocationSample1();
        var actual = plantLocationMapper.toEntity(plantLocationMapper.toDto(expected));
        assertPlantLocationAllPropertiesEquals(expected, actual);
    }
}

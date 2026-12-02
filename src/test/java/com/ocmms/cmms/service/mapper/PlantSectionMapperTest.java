package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.PlantSectionAsserts.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlantSectionMapperTest {

    private PlantSectionMapper plantSectionMapper;

    @BeforeEach
    void setUp() {
        plantSectionMapper = new PlantSectionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPlantSectionSample1();
        var actual = plantSectionMapper.toEntity(plantSectionMapper.toDto(expected));
        assertPlantSectionAllPropertiesEquals(expected, actual);
    }
}

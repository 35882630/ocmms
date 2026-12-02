package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialDisciplineAsserts.*;
import static com.ocmms.cmms.domain.MaterialDisciplineTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialDisciplineMapperTest {

    private MaterialDisciplineMapper materialDisciplineMapper;

    @BeforeEach
    void setUp() {
        materialDisciplineMapper = new MaterialDisciplineMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialDisciplineSample1();
        var actual = materialDisciplineMapper.toEntity(materialDisciplineMapper.toDto(expected));
        assertMaterialDisciplineAllPropertiesEquals(expected, actual);
    }
}

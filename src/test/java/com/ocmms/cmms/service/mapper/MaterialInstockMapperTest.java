package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialInstockAsserts.*;
import static com.ocmms.cmms.domain.MaterialInstockTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialInstockMapperTest {

    private MaterialInstockMapper materialInstockMapper;

    @BeforeEach
    void setUp() {
        materialInstockMapper = new MaterialInstockMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialInstockSample1();
        var actual = materialInstockMapper.toEntity(materialInstockMapper.toDto(expected));
        assertMaterialInstockAllPropertiesEquals(expected, actual);
    }
}

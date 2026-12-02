package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialTypeAsserts.*;
import static com.ocmms.cmms.domain.MaterialTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialTypeMapperTest {

    private MaterialTypeMapper materialTypeMapper;

    @BeforeEach
    void setUp() {
        materialTypeMapper = new MaterialTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialTypeSample1();
        var actual = materialTypeMapper.toEntity(materialTypeMapper.toDto(expected));
        assertMaterialTypeAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialCategoryAsserts.*;
import static com.ocmms.cmms.domain.MaterialCategoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialCategoryMapperTest {

    private MaterialCategoryMapper materialCategoryMapper;

    @BeforeEach
    void setUp() {
        materialCategoryMapper = new MaterialCategoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialCategorySample1();
        var actual = materialCategoryMapper.toEntity(materialCategoryMapper.toDto(expected));
        assertMaterialCategoryAllPropertiesEquals(expected, actual);
    }
}

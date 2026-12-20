package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialInventoryCountAsserts.*;
import static com.ocmms.cmms.domain.MaterialInventoryCountTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountMapperTest {

    private MaterialInventoryCountMapper materialInventoryCountMapper;

    @BeforeEach
    void setUp() {
        materialInventoryCountMapper = new MaterialInventoryCountMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialInventoryCountSample1();
        var actual = materialInventoryCountMapper.toEntity(materialInventoryCountMapper.toDto(expected));
        assertMaterialInventoryCountAllPropertiesEquals(expected, actual);
    }
}

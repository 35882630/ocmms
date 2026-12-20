package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialInventoryCountItemAsserts.*;
import static com.ocmms.cmms.domain.MaterialInventoryCountItemTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountItemMapperTest {

    private MaterialInventoryCountItemMapper materialInventoryCountItemMapper;

    @BeforeEach
    void setUp() {
        materialInventoryCountItemMapper = new MaterialInventoryCountItemMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialInventoryCountItemSample1();
        var actual = materialInventoryCountItemMapper.toEntity(materialInventoryCountItemMapper.toDto(expected));
        assertMaterialInventoryCountItemAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.EquipmentCategoryAsserts.*;
import static com.ocmms.cmms.domain.EquipmentCategoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EquipmentCategoryMapperTest {

    private EquipmentCategoryMapper equipmentCategoryMapper;

    @BeforeEach
    void setUp() {
        equipmentCategoryMapper = new EquipmentCategoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEquipmentCategorySample1();
        var actual = equipmentCategoryMapper.toEntity(equipmentCategoryMapper.toDto(expected));
        assertEquipmentCategoryAllPropertiesEquals(expected, actual);
    }
}

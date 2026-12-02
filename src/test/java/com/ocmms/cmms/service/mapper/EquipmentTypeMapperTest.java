package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.EquipmentTypeAsserts.*;
import static com.ocmms.cmms.domain.EquipmentTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EquipmentTypeMapperTest {

    private EquipmentTypeMapper equipmentTypeMapper;

    @BeforeEach
    void setUp() {
        equipmentTypeMapper = new EquipmentTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEquipmentTypeSample1();
        var actual = equipmentTypeMapper.toEntity(equipmentTypeMapper.toDto(expected));
        assertEquipmentTypeAllPropertiesEquals(expected, actual);
    }
}

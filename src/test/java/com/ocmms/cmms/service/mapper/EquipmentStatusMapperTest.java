package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.EquipmentStatusAsserts.*;
import static com.ocmms.cmms.domain.EquipmentStatusTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EquipmentStatusMapperTest {

    private EquipmentStatusMapper equipmentStatusMapper;

    @BeforeEach
    void setUp() {
        equipmentStatusMapper = new EquipmentStatusMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEquipmentStatusSample1();
        var actual = equipmentStatusMapper.toEntity(equipmentStatusMapper.toDto(expected));
        assertEquipmentStatusAllPropertiesEquals(expected, actual);
    }
}

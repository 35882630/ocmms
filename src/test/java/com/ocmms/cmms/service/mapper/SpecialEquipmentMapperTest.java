package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SpecialEquipmentAsserts.*;
import static com.ocmms.cmms.domain.SpecialEquipmentTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpecialEquipmentMapperTest {

    private SpecialEquipmentMapper specialEquipmentMapper;

    @BeforeEach
    void setUp() {
        specialEquipmentMapper = new SpecialEquipmentMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSpecialEquipmentSample1();
        var actual = specialEquipmentMapper.toEntity(specialEquipmentMapper.toDto(expected));
        assertSpecialEquipmentAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.UnitOfMeasureAsserts.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UnitOfMeasureMapperTest {

    private UnitOfMeasureMapper unitOfMeasureMapper;

    @BeforeEach
    void setUp() {
        unitOfMeasureMapper = new UnitOfMeasureMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getUnitOfMeasureSample1();
        var actual = unitOfMeasureMapper.toEntity(unitOfMeasureMapper.toDto(expected));
        assertUnitOfMeasureAllPropertiesEquals(expected, actual);
    }
}

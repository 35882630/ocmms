package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.MaterialOutstockAsserts.*;
import static com.ocmms.cmms.domain.MaterialOutstockTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaterialOutstockMapperTest {

    private MaterialOutstockMapper materialOutstockMapper;

    @BeforeEach
    void setUp() {
        materialOutstockMapper = new MaterialOutstockMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMaterialOutstockSample1();
        var actual = materialOutstockMapper.toEntity(materialOutstockMapper.toDto(expected));
        assertMaterialOutstockAllPropertiesEquals(expected, actual);
    }
}

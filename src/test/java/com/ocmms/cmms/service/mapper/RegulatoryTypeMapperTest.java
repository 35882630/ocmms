package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.RegulatoryTypeAsserts.*;
import static com.ocmms.cmms.domain.RegulatoryTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegulatoryTypeMapperTest {

    private RegulatoryTypeMapper regulatoryTypeMapper;

    @BeforeEach
    void setUp() {
        regulatoryTypeMapper = new RegulatoryTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRegulatoryTypeSample1();
        var actual = regulatoryTypeMapper.toEntity(regulatoryTypeMapper.toDto(expected));
        assertRegulatoryTypeAllPropertiesEquals(expected, actual);
    }
}

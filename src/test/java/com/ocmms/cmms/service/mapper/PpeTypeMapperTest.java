package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.PpeTypeAsserts.*;
import static com.ocmms.cmms.domain.PpeTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PpeTypeMapperTest {

    private PpeTypeMapper ppeTypeMapper;

    @BeforeEach
    void setUp() {
        ppeTypeMapper = new PpeTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPpeTypeSample1();
        var actual = ppeTypeMapper.toEntity(ppeTypeMapper.toDto(expected));
        assertPpeTypeAllPropertiesEquals(expected, actual);
    }
}

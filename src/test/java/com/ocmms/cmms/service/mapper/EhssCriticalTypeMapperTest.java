package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.EhssCriticalTypeAsserts.*;
import static com.ocmms.cmms.domain.EhssCriticalTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EhssCriticalTypeMapperTest {

    private EhssCriticalTypeMapper ehssCriticalTypeMapper;

    @BeforeEach
    void setUp() {
        ehssCriticalTypeMapper = new EhssCriticalTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEhssCriticalTypeSample1();
        var actual = ehssCriticalTypeMapper.toEntity(ehssCriticalTypeMapper.toDto(expected));
        assertEhssCriticalTypeAllPropertiesEquals(expected, actual);
    }
}

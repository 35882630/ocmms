package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OtDataSourceAsserts.*;
import static com.ocmms.cmms.domain.OtDataSourceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OtDataSourceMapperTest {

    private OtDataSourceMapper otDataSourceMapper;

    @BeforeEach
    void setUp() {
        otDataSourceMapper = new OtDataSourceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOtDataSourceSample1();
        var actual = otDataSourceMapper.toEntity(otDataSourceMapper.toDto(expected));
        assertOtDataSourceAllPropertiesEquals(expected, actual);
    }
}

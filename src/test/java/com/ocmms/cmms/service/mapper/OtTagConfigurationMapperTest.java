package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OtTagConfigurationAsserts.*;
import static com.ocmms.cmms.domain.OtTagConfigurationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OtTagConfigurationMapperTest {

    private OtTagConfigurationMapper otTagConfigurationMapper;

    @BeforeEach
    void setUp() {
        otTagConfigurationMapper = new OtTagConfigurationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOtTagConfigurationSample1();
        var actual = otTagConfigurationMapper.toEntity(otTagConfigurationMapper.toDto(expected));
        assertOtTagConfigurationAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ArtemisConfigurationAsserts.*;
import static com.ocmms.cmms.domain.ArtemisConfigurationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArtemisConfigurationMapperTest {

    private ArtemisConfigurationMapper artemisConfigurationMapper;

    @BeforeEach
    void setUp() {
        artemisConfigurationMapper = new ArtemisConfigurationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getArtemisConfigurationSample1();
        var actual = artemisConfigurationMapper.toEntity(artemisConfigurationMapper.toDto(expected));
        assertArtemisConfigurationAllPropertiesEquals(expected, actual);
    }
}

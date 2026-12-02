package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LowTemperatureWorkPermitAsserts.*;
import static com.ocmms.cmms.domain.LowTemperatureWorkPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LowTemperatureWorkPermitMapperTest {

    private LowTemperatureWorkPermitMapper lowTemperatureWorkPermitMapper;

    @BeforeEach
    void setUp() {
        lowTemperatureWorkPermitMapper = new LowTemperatureWorkPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLowTemperatureWorkPermitSample1();
        var actual = lowTemperatureWorkPermitMapper.toEntity(lowTemperatureWorkPermitMapper.toDto(expected));
        assertLowTemperatureWorkPermitAllPropertiesEquals(expected, actual);
    }
}

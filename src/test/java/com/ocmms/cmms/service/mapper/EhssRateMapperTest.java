package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.EhssRateAsserts.*;
import static com.ocmms.cmms.domain.EhssRateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EhssRateMapperTest {

    private EhssRateMapper ehssRateMapper;

    @BeforeEach
    void setUp() {
        ehssRateMapper = new EhssRateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEhssRateSample1();
        var actual = ehssRateMapper.toEntity(ehssRateMapper.toDto(expected));
        assertEhssRateAllPropertiesEquals(expected, actual);
    }
}

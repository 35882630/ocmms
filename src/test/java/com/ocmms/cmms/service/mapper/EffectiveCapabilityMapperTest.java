package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.EffectiveCapabilityAsserts.*;
import static com.ocmms.cmms.domain.EffectiveCapabilityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EffectiveCapabilityMapperTest {

    private EffectiveCapabilityMapper effectiveCapabilityMapper;

    @BeforeEach
    void setUp() {
        effectiveCapabilityMapper = new EffectiveCapabilityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEffectiveCapabilitySample1();
        var actual = effectiveCapabilityMapper.toEntity(effectiveCapabilityMapper.toDto(expected));
        assertEffectiveCapabilityAllPropertiesEquals(expected, actual);
    }
}

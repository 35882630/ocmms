package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.RadiationWorkPermitAsserts.*;
import static com.ocmms.cmms.domain.RadiationWorkPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RadiationWorkPermitMapperTest {

    private RadiationWorkPermitMapper radiationWorkPermitMapper;

    @BeforeEach
    void setUp() {
        radiationWorkPermitMapper = new RadiationWorkPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRadiationWorkPermitSample1();
        var actual = radiationWorkPermitMapper.toEntity(radiationWorkPermitMapper.toDto(expected));
        assertRadiationWorkPermitAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.SolarPanelModelAsserts.*;
import static com.ocmms.cmms.domain.SolarPanelModelTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SolarPanelModelMapperTest {

    private SolarPanelModelMapper solarPanelModelMapper;

    @BeforeEach
    void setUp() {
        solarPanelModelMapper = new SolarPanelModelMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSolarPanelModelSample1();
        var actual = solarPanelModelMapper.toEntity(solarPanelModelMapper.toDto(expected));
        assertSolarPanelModelAllPropertiesEquals(expected, actual);
    }
}

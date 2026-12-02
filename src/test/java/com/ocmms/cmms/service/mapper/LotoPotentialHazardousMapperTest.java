package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LotoPotentialHazardousAsserts.*;
import static com.ocmms.cmms.domain.LotoPotentialHazardousTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LotoPotentialHazardousMapperTest {

    private LotoPotentialHazardousMapper lotoPotentialHazardousMapper;

    @BeforeEach
    void setUp() {
        lotoPotentialHazardousMapper = new LotoPotentialHazardousMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLotoPotentialHazardousSample1();
        var actual = lotoPotentialHazardousMapper.toEntity(lotoPotentialHazardousMapper.toDto(expected));
        assertLotoPotentialHazardousAllPropertiesEquals(expected, actual);
    }
}

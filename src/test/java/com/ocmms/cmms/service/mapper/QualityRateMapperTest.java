package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.QualityRateAsserts.*;
import static com.ocmms.cmms.domain.QualityRateTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class QualityRateMapperTest {

    private QualityRateMapper qualityRateMapper;

    @BeforeEach
    void setUp() {
        qualityRateMapper = new QualityRateMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getQualityRateSample1();
        var actual = qualityRateMapper.toEntity(qualityRateMapper.toDto(expected));
        assertQualityRateAllPropertiesEquals(expected, actual);
    }
}

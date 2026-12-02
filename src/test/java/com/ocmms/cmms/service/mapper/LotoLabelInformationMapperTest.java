package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LotoLabelInformationAsserts.*;
import static com.ocmms.cmms.domain.LotoLabelInformationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LotoLabelInformationMapperTest {

    private LotoLabelInformationMapper lotoLabelInformationMapper;

    @BeforeEach
    void setUp() {
        lotoLabelInformationMapper = new LotoLabelInformationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLotoLabelInformationSample1();
        var actual = lotoLabelInformationMapper.toEntity(lotoLabelInformationMapper.toDto(expected));
        assertLotoLabelInformationAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LotoGeneralInformationAsserts.*;
import static com.ocmms.cmms.domain.LotoGeneralInformationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LotoGeneralInformationMapperTest {

    private LotoGeneralInformationMapper lotoGeneralInformationMapper;

    @BeforeEach
    void setUp() {
        lotoGeneralInformationMapper = new LotoGeneralInformationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLotoGeneralInformationSample1();
        var actual = lotoGeneralInformationMapper.toEntity(lotoGeneralInformationMapper.toDto(expected));
        assertLotoGeneralInformationAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LotoHazardousPointAsserts.*;
import static com.ocmms.cmms.domain.LotoHazardousPointTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LotoHazardousPointMapperTest {

    private LotoHazardousPointMapper lotoHazardousPointMapper;

    @BeforeEach
    void setUp() {
        lotoHazardousPointMapper = new LotoHazardousPointMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLotoHazardousPointSample1();
        var actual = lotoHazardousPointMapper.toEntity(lotoHazardousPointMapper.toDto(expected));
        assertLotoHazardousPointAllPropertiesEquals(expected, actual);
    }
}

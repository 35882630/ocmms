package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OnStreamFactorAsserts.*;
import static com.ocmms.cmms.domain.OnStreamFactorTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OnStreamFactorMapperTest {

    private OnStreamFactorMapper onStreamFactorMapper;

    @BeforeEach
    void setUp() {
        onStreamFactorMapper = new OnStreamFactorMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOnStreamFactorSample1();
        var actual = onStreamFactorMapper.toEntity(onStreamFactorMapper.toDto(expected));
        assertOnStreamFactorAllPropertiesEquals(expected, actual);
    }
}

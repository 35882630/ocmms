package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.AbcIndicatorAsserts.*;
import static com.ocmms.cmms.domain.AbcIndicatorTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AbcIndicatorMapperTest {

    private AbcIndicatorMapper abcIndicatorMapper;

    @BeforeEach
    void setUp() {
        abcIndicatorMapper = new AbcIndicatorMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAbcIndicatorSample1();
        var actual = abcIndicatorMapper.toEntity(abcIndicatorMapper.toDto(expected));
        assertAbcIndicatorAllPropertiesEquals(expected, actual);
    }
}

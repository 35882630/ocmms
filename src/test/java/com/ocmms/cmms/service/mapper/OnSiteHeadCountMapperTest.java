package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.OnSiteHeadCountAsserts.*;
import static com.ocmms.cmms.domain.OnSiteHeadCountTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OnSiteHeadCountMapperTest {

    private OnSiteHeadCountMapper onSiteHeadCountMapper;

    @BeforeEach
    void setUp() {
        onSiteHeadCountMapper = new OnSiteHeadCountMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOnSiteHeadCountSample1();
        var actual = onSiteHeadCountMapper.toEntity(onSiteHeadCountMapper.toDto(expected));
        assertOnSiteHeadCountAllPropertiesEquals(expected, actual);
    }
}

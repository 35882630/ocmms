package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.HotWorkPermitAsserts.*;
import static com.ocmms.cmms.domain.HotWorkPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HotWorkPermitMapperTest {

    private HotWorkPermitMapper hotWorkPermitMapper;

    @BeforeEach
    void setUp() {
        hotWorkPermitMapper = new HotWorkPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getHotWorkPermitSample1();
        var actual = hotWorkPermitMapper.toEntity(hotWorkPermitMapper.toDto(expected));
        assertHotWorkPermitAllPropertiesEquals(expected, actual);
    }
}

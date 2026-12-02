package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ExcavationPermitAsserts.*;
import static com.ocmms.cmms.domain.ExcavationPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExcavationPermitMapperTest {

    private ExcavationPermitMapper excavationPermitMapper;

    @BeforeEach
    void setUp() {
        excavationPermitMapper = new ExcavationPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getExcavationPermitSample1();
        var actual = excavationPermitMapper.toEntity(excavationPermitMapper.toDto(expected));
        assertExcavationPermitAllPropertiesEquals(expected, actual);
    }
}

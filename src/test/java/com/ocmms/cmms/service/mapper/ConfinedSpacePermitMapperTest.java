package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ConfinedSpacePermitAsserts.*;
import static com.ocmms.cmms.domain.ConfinedSpacePermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ConfinedSpacePermitMapperTest {

    private ConfinedSpacePermitMapper confinedSpacePermitMapper;

    @BeforeEach
    void setUp() {
        confinedSpacePermitMapper = new ConfinedSpacePermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getConfinedSpacePermitSample1();
        var actual = confinedSpacePermitMapper.toEntity(confinedSpacePermitMapper.toDto(expected));
        assertConfinedSpacePermitAllPropertiesEquals(expected, actual);
    }
}

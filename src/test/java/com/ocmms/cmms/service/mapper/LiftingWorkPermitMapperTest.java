package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.LiftingWorkPermitAsserts.*;
import static com.ocmms.cmms.domain.LiftingWorkPermitTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LiftingWorkPermitMapperTest {

    private LiftingWorkPermitMapper liftingWorkPermitMapper;

    @BeforeEach
    void setUp() {
        liftingWorkPermitMapper = new LiftingWorkPermitMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLiftingWorkPermitSample1();
        var actual = liftingWorkPermitMapper.toEntity(liftingWorkPermitMapper.toDto(expected));
        assertLiftingWorkPermitAllPropertiesEquals(expected, actual);
    }
}

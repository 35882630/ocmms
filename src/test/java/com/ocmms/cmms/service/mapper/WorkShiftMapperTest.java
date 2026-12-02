package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkShiftAsserts.*;
import static com.ocmms.cmms.domain.WorkShiftTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkShiftMapperTest {

    private WorkShiftMapper workShiftMapper;

    @BeforeEach
    void setUp() {
        workShiftMapper = new WorkShiftMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkShiftSample1();
        var actual = workShiftMapper.toEntity(workShiftMapper.toDto(expected));
        assertWorkShiftAllPropertiesEquals(expected, actual);
    }
}

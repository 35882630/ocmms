package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ShiftAssignmentAsserts.*;
import static com.ocmms.cmms.domain.ShiftAssignmentTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShiftAssignmentMapperTest {

    private ShiftAssignmentMapper shiftAssignmentMapper;

    @BeforeEach
    void setUp() {
        shiftAssignmentMapper = new ShiftAssignmentMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getShiftAssignmentSample1();
        var actual = shiftAssignmentMapper.toEntity(shiftAssignmentMapper.toDto(expected));
        assertShiftAssignmentAllPropertiesEquals(expected, actual);
    }
}

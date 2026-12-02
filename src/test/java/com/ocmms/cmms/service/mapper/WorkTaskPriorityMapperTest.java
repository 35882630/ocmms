package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkTaskPriorityAsserts.*;
import static com.ocmms.cmms.domain.WorkTaskPriorityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkTaskPriorityMapperTest {

    private WorkTaskPriorityMapper workTaskPriorityMapper;

    @BeforeEach
    void setUp() {
        workTaskPriorityMapper = new WorkTaskPriorityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkTaskPrioritySample1();
        var actual = workTaskPriorityMapper.toEntity(workTaskPriorityMapper.toDto(expected));
        assertWorkTaskPriorityAllPropertiesEquals(expected, actual);
    }
}

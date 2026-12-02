package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkTaskAsserts.*;
import static com.ocmms.cmms.domain.WorkTaskTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkTaskMapperTest {

    private WorkTaskMapper workTaskMapper;

    @BeforeEach
    void setUp() {
        workTaskMapper = new WorkTaskMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkTaskSample1();
        var actual = workTaskMapper.toEntity(workTaskMapper.toDto(expected));
        assertWorkTaskAllPropertiesEquals(expected, actual);
    }
}

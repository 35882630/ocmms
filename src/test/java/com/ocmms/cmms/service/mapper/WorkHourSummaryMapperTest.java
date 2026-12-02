package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkHourSummaryAsserts.*;
import static com.ocmms.cmms.domain.WorkHourSummaryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkHourSummaryMapperTest {

    private WorkHourSummaryMapper workHourSummaryMapper;

    @BeforeEach
    void setUp() {
        workHourSummaryMapper = new WorkHourSummaryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkHourSummarySample1();
        var actual = workHourSummaryMapper.toEntity(workHourSummaryMapper.toDto(expected));
        assertWorkHourSummaryAllPropertiesEquals(expected, actual);
    }
}

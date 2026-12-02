package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProjectSummaryAsserts.*;
import static com.ocmms.cmms.domain.ProjectSummaryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectSummaryMapperTest {

    private ProjectSummaryMapper projectSummaryMapper;

    @BeforeEach
    void setUp() {
        projectSummaryMapper = new ProjectSummaryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectSummarySample1();
        var actual = projectSummaryMapper.toEntity(projectSummaryMapper.toDto(expected));
        assertProjectSummaryAllPropertiesEquals(expected, actual);
    }
}

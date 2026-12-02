package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProjectPlanAsserts.*;
import static com.ocmms.cmms.domain.ProjectPlanTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectPlanMapperTest {

    private ProjectPlanMapper projectPlanMapper;

    @BeforeEach
    void setUp() {
        projectPlanMapper = new ProjectPlanMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectPlanSample1();
        var actual = projectPlanMapper.toEntity(projectPlanMapper.toDto(expected));
        assertProjectPlanAllPropertiesEquals(expected, actual);
    }
}

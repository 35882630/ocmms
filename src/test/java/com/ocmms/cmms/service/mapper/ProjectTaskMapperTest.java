package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProjectTaskAsserts.*;
import static com.ocmms.cmms.domain.ProjectTaskTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectTaskMapperTest {

    private ProjectTaskMapper projectTaskMapper;

    @BeforeEach
    void setUp() {
        projectTaskMapper = new ProjectTaskMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectTaskSample1();
        var actual = projectTaskMapper.toEntity(projectTaskMapper.toDto(expected));
        assertProjectTaskAllPropertiesEquals(expected, actual);
    }
}

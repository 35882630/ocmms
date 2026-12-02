package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProjectCostRecordAsserts.*;
import static com.ocmms.cmms.domain.ProjectCostRecordTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectCostRecordMapperTest {

    private ProjectCostRecordMapper projectCostRecordMapper;

    @BeforeEach
    void setUp() {
        projectCostRecordMapper = new ProjectCostRecordMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectCostRecordSample1();
        var actual = projectCostRecordMapper.toEntity(projectCostRecordMapper.toDto(expected));
        assertProjectCostRecordAllPropertiesEquals(expected, actual);
    }
}

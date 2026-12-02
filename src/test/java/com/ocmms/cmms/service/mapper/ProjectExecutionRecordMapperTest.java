package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProjectExecutionRecordAsserts.*;
import static com.ocmms.cmms.domain.ProjectExecutionRecordTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectExecutionRecordMapperTest {

    private ProjectExecutionRecordMapper projectExecutionRecordMapper;

    @BeforeEach
    void setUp() {
        projectExecutionRecordMapper = new ProjectExecutionRecordMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectExecutionRecordSample1();
        var actual = projectExecutionRecordMapper.toEntity(projectExecutionRecordMapper.toDto(expected));
        assertProjectExecutionRecordAllPropertiesEquals(expected, actual);
    }
}

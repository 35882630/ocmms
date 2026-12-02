package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.ProjectResourceAllocationAsserts.*;
import static com.ocmms.cmms.domain.ProjectResourceAllocationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectResourceAllocationMapperTest {

    private ProjectResourceAllocationMapper projectResourceAllocationMapper;

    @BeforeEach
    void setUp() {
        projectResourceAllocationMapper = new ProjectResourceAllocationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectResourceAllocationSample1();
        var actual = projectResourceAllocationMapper.toEntity(projectResourceAllocationMapper.toDto(expected));
        assertProjectResourceAllocationAllPropertiesEquals(expected, actual);
    }
}

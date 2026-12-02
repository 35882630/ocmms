package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.WorkTaskCategoryAsserts.*;
import static com.ocmms.cmms.domain.WorkTaskCategoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkTaskCategoryMapperTest {

    private WorkTaskCategoryMapper workTaskCategoryMapper;

    @BeforeEach
    void setUp() {
        workTaskCategoryMapper = new WorkTaskCategoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkTaskCategorySample1();
        var actual = workTaskCategoryMapper.toEntity(workTaskCategoryMapper.toDto(expected));
        assertWorkTaskCategoryAllPropertiesEquals(expected, actual);
    }
}

package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DashboardTopicAsserts.*;
import static com.ocmms.cmms.domain.DashboardTopicTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DashboardTopicMapperTest {

    private DashboardTopicMapper dashboardTopicMapper;

    @BeforeEach
    void setUp() {
        dashboardTopicMapper = new DashboardTopicMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDashboardTopicSample1();
        var actual = dashboardTopicMapper.toEntity(dashboardTopicMapper.toDto(expected));
        assertDashboardTopicAllPropertiesEquals(expected, actual);
    }
}

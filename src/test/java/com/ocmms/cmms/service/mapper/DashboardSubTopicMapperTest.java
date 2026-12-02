package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DashboardSubTopicAsserts.*;
import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DashboardSubTopicMapperTest {

    private DashboardSubTopicMapper dashboardSubTopicMapper;

    @BeforeEach
    void setUp() {
        dashboardSubTopicMapper = new DashboardSubTopicMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDashboardSubTopicSample1();
        var actual = dashboardSubTopicMapper.toEntity(dashboardSubTopicMapper.toDto(expected));
        assertDashboardSubTopicAllPropertiesEquals(expected, actual);
    }
}

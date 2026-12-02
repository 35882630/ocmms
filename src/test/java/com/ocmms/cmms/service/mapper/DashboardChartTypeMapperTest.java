package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DashboardChartTypeAsserts.*;
import static com.ocmms.cmms.domain.DashboardChartTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DashboardChartTypeMapperTest {

    private DashboardChartTypeMapper dashboardChartTypeMapper;

    @BeforeEach
    void setUp() {
        dashboardChartTypeMapper = new DashboardChartTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDashboardChartTypeSample1();
        var actual = dashboardChartTypeMapper.toEntity(dashboardChartTypeMapper.toDto(expected));
        assertDashboardChartTypeAllPropertiesEquals(expected, actual);
    }
}

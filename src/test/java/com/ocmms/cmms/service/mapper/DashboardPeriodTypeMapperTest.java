package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DashboardPeriodTypeAsserts.*;
import static com.ocmms.cmms.domain.DashboardPeriodTypeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DashboardPeriodTypeMapperTest {

    private DashboardPeriodTypeMapper dashboardPeriodTypeMapper;

    @BeforeEach
    void setUp() {
        dashboardPeriodTypeMapper = new DashboardPeriodTypeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDashboardPeriodTypeSample1();
        var actual = dashboardPeriodTypeMapper.toEntity(dashboardPeriodTypeMapper.toDto(expected));
        assertDashboardPeriodTypeAllPropertiesEquals(expected, actual);
    }
}

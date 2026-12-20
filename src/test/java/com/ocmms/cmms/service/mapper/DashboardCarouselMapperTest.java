package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DashboardCarouselAsserts.*;
import static com.ocmms.cmms.domain.DashboardCarouselTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DashboardCarouselMapperTest {

    private DashboardCarouselMapper dashboardCarouselMapper;

    @BeforeEach
    void setUp() {
        dashboardCarouselMapper = new DashboardCarouselMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDashboardCarouselSample1();
        var actual = dashboardCarouselMapper.toEntity(dashboardCarouselMapper.toDto(expected));
        assertDashboardCarouselAllPropertiesEquals(expected, actual);
    }
}

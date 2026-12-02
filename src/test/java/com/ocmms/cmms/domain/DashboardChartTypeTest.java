package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardChartTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardChartTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardChartType.class);
        DashboardChartType dashboardChartType1 = getDashboardChartTypeSample1();
        DashboardChartType dashboardChartType2 = new DashboardChartType();
        assertThat(dashboardChartType1).isNotEqualTo(dashboardChartType2);

        dashboardChartType2.setId(dashboardChartType1.getId());
        assertThat(dashboardChartType1).isEqualTo(dashboardChartType2);

        dashboardChartType2 = getDashboardChartTypeSample2();
        assertThat(dashboardChartType1).isNotEqualTo(dashboardChartType2);
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardPeriodTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardPeriodTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardPeriodType.class);
        DashboardPeriodType dashboardPeriodType1 = getDashboardPeriodTypeSample1();
        DashboardPeriodType dashboardPeriodType2 = new DashboardPeriodType();
        assertThat(dashboardPeriodType1).isNotEqualTo(dashboardPeriodType2);

        dashboardPeriodType2.setId(dashboardPeriodType1.getId());
        assertThat(dashboardPeriodType1).isEqualTo(dashboardPeriodType2);

        dashboardPeriodType2 = getDashboardPeriodTypeSample2();
        assertThat(dashboardPeriodType1).isNotEqualTo(dashboardPeriodType2);
    }
}

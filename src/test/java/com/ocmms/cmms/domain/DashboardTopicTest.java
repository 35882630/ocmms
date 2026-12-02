package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardTopicTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardTopicTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardTopic.class);
        DashboardTopic dashboardTopic1 = getDashboardTopicSample1();
        DashboardTopic dashboardTopic2 = new DashboardTopic();
        assertThat(dashboardTopic1).isNotEqualTo(dashboardTopic2);

        dashboardTopic2.setId(dashboardTopic1.getId());
        assertThat(dashboardTopic1).isEqualTo(dashboardTopic2);

        dashboardTopic2 = getDashboardTopicSample2();
        assertThat(dashboardTopic1).isNotEqualTo(dashboardTopic2);
    }
}

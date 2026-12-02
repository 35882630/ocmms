package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.DashboardTopicTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OtTagConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardSubTopicTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardSubTopic.class);
        DashboardSubTopic dashboardSubTopic1 = getDashboardSubTopicSample1();
        DashboardSubTopic dashboardSubTopic2 = new DashboardSubTopic();
        assertThat(dashboardSubTopic1).isNotEqualTo(dashboardSubTopic2);

        dashboardSubTopic2.setId(dashboardSubTopic1.getId());
        assertThat(dashboardSubTopic1).isEqualTo(dashboardSubTopic2);

        dashboardSubTopic2 = getDashboardSubTopicSample2();
        assertThat(dashboardSubTopic1).isNotEqualTo(dashboardSubTopic2);
    }

    @Test
    void dashboardTopicTest() {
        DashboardSubTopic dashboardSubTopic = getDashboardSubTopicRandomSampleGenerator();
        DashboardTopic dashboardTopicBack = getDashboardTopicRandomSampleGenerator();

        dashboardSubTopic.setDashboardTopic(dashboardTopicBack);
        assertThat(dashboardSubTopic.getDashboardTopic()).isEqualTo(dashboardTopicBack);

        dashboardSubTopic.dashboardTopic(null);
        assertThat(dashboardSubTopic.getDashboardTopic()).isNull();
    }

    @Test
    void ownerTest() {
        DashboardSubTopic dashboardSubTopic = getDashboardSubTopicRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        dashboardSubTopic.setOwner(organizationMemberBack);
        assertThat(dashboardSubTopic.getOwner()).isEqualTo(organizationMemberBack);

        dashboardSubTopic.owner(null);
        assertThat(dashboardSubTopic.getOwner()).isNull();
    }

    @Test
    void otTagNameTest() {
        DashboardSubTopic dashboardSubTopic = getDashboardSubTopicRandomSampleGenerator();
        OtTagConfiguration otTagConfigurationBack = getOtTagConfigurationRandomSampleGenerator();

        dashboardSubTopic.setOtTagName(otTagConfigurationBack);
        assertThat(dashboardSubTopic.getOtTagName()).isEqualTo(otTagConfigurationBack);

        dashboardSubTopic.otTagName(null);
        assertThat(dashboardSubTopic.getOtTagName()).isNull();
    }
}

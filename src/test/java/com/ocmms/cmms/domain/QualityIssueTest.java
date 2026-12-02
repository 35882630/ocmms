package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.QualityIssueTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class QualityIssueTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(QualityIssue.class);
        QualityIssue qualityIssue1 = getQualityIssueSample1();
        QualityIssue qualityIssue2 = new QualityIssue();
        assertThat(qualityIssue1).isNotEqualTo(qualityIssue2);

        qualityIssue2.setId(qualityIssue1.getId());
        assertThat(qualityIssue1).isEqualTo(qualityIssue2);

        qualityIssue2 = getQualityIssueSample2();
        assertThat(qualityIssue1).isNotEqualTo(qualityIssue2);
    }

    @Test
    void uomTest() {
        QualityIssue qualityIssue = getQualityIssueRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        qualityIssue.setUom(unitOfMeasureBack);
        assertThat(qualityIssue.getUom()).isEqualTo(unitOfMeasureBack);

        qualityIssue.uom(null);
        assertThat(qualityIssue.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        QualityIssue qualityIssue = getQualityIssueRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        qualityIssue.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(qualityIssue.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        qualityIssue.dashboardSubTopic(null);
        assertThat(qualityIssue.getDashboardSubTopic()).isNull();
    }
}

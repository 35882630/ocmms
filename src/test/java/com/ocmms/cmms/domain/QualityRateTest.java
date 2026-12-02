package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.QualityRateTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class QualityRateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(QualityRate.class);
        QualityRate qualityRate1 = getQualityRateSample1();
        QualityRate qualityRate2 = new QualityRate();
        assertThat(qualityRate1).isNotEqualTo(qualityRate2);

        qualityRate2.setId(qualityRate1.getId());
        assertThat(qualityRate1).isEqualTo(qualityRate2);

        qualityRate2 = getQualityRateSample2();
        assertThat(qualityRate1).isNotEqualTo(qualityRate2);
    }

    @Test
    void uomTest() {
        QualityRate qualityRate = getQualityRateRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        qualityRate.setUom(unitOfMeasureBack);
        assertThat(qualityRate.getUom()).isEqualTo(unitOfMeasureBack);

        qualityRate.uom(null);
        assertThat(qualityRate.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        QualityRate qualityRate = getQualityRateRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        qualityRate.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(qualityRate.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        qualityRate.dashboardSubTopic(null);
        assertThat(qualityRate.getDashboardSubTopic()).isNull();
    }
}

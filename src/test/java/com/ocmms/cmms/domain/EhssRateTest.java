package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.EhssRateTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EhssRateTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EhssRate.class);
        EhssRate ehssRate1 = getEhssRateSample1();
        EhssRate ehssRate2 = new EhssRate();
        assertThat(ehssRate1).isNotEqualTo(ehssRate2);

        ehssRate2.setId(ehssRate1.getId());
        assertThat(ehssRate1).isEqualTo(ehssRate2);

        ehssRate2 = getEhssRateSample2();
        assertThat(ehssRate1).isNotEqualTo(ehssRate2);
    }

    @Test
    void uomTest() {
        EhssRate ehssRate = getEhssRateRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        ehssRate.setUom(unitOfMeasureBack);
        assertThat(ehssRate.getUom()).isEqualTo(unitOfMeasureBack);

        ehssRate.uom(null);
        assertThat(ehssRate.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        EhssRate ehssRate = getEhssRateRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        ehssRate.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(ehssRate.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        ehssRate.dashboardSubTopic(null);
        assertThat(ehssRate.getDashboardSubTopic()).isNull();
    }
}

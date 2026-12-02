package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.OnStreamFactorTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OnStreamFactorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OnStreamFactor.class);
        OnStreamFactor onStreamFactor1 = getOnStreamFactorSample1();
        OnStreamFactor onStreamFactor2 = new OnStreamFactor();
        assertThat(onStreamFactor1).isNotEqualTo(onStreamFactor2);

        onStreamFactor2.setId(onStreamFactor1.getId());
        assertThat(onStreamFactor1).isEqualTo(onStreamFactor2);

        onStreamFactor2 = getOnStreamFactorSample2();
        assertThat(onStreamFactor1).isNotEqualTo(onStreamFactor2);
    }

    @Test
    void uomTest() {
        OnStreamFactor onStreamFactor = getOnStreamFactorRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        onStreamFactor.setUom(unitOfMeasureBack);
        assertThat(onStreamFactor.getUom()).isEqualTo(unitOfMeasureBack);

        onStreamFactor.uom(null);
        assertThat(onStreamFactor.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        OnStreamFactor onStreamFactor = getOnStreamFactorRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        onStreamFactor.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(onStreamFactor.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        onStreamFactor.dashboardSubTopic(null);
        assertThat(onStreamFactor.getDashboardSubTopic()).isNull();
    }
}

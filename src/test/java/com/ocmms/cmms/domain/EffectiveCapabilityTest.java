package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.EffectiveCapabilityTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EffectiveCapabilityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EffectiveCapability.class);
        EffectiveCapability effectiveCapability1 = getEffectiveCapabilitySample1();
        EffectiveCapability effectiveCapability2 = new EffectiveCapability();
        assertThat(effectiveCapability1).isNotEqualTo(effectiveCapability2);

        effectiveCapability2.setId(effectiveCapability1.getId());
        assertThat(effectiveCapability1).isEqualTo(effectiveCapability2);

        effectiveCapability2 = getEffectiveCapabilitySample2();
        assertThat(effectiveCapability1).isNotEqualTo(effectiveCapability2);
    }

    @Test
    void uomTest() {
        EffectiveCapability effectiveCapability = getEffectiveCapabilityRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        effectiveCapability.setUom(unitOfMeasureBack);
        assertThat(effectiveCapability.getUom()).isEqualTo(unitOfMeasureBack);

        effectiveCapability.uom(null);
        assertThat(effectiveCapability.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        EffectiveCapability effectiveCapability = getEffectiveCapabilityRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        effectiveCapability.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(effectiveCapability.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        effectiveCapability.dashboardSubTopic(null);
        assertThat(effectiveCapability.getDashboardSubTopic()).isNull();
    }
}

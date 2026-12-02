package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.CustomerVoiceTestSamples.*;
import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CustomerVoiceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CustomerVoice.class);
        CustomerVoice customerVoice1 = getCustomerVoiceSample1();
        CustomerVoice customerVoice2 = new CustomerVoice();
        assertThat(customerVoice1).isNotEqualTo(customerVoice2);

        customerVoice2.setId(customerVoice1.getId());
        assertThat(customerVoice1).isEqualTo(customerVoice2);

        customerVoice2 = getCustomerVoiceSample2();
        assertThat(customerVoice1).isNotEqualTo(customerVoice2);
    }

    @Test
    void uomTest() {
        CustomerVoice customerVoice = getCustomerVoiceRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        customerVoice.setUom(unitOfMeasureBack);
        assertThat(customerVoice.getUom()).isEqualTo(unitOfMeasureBack);

        customerVoice.uom(null);
        assertThat(customerVoice.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        CustomerVoice customerVoice = getCustomerVoiceRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        customerVoice.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(customerVoice.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        customerVoice.dashboardSubTopic(null);
        assertThat(customerVoice.getDashboardSubTopic()).isNull();
    }
}

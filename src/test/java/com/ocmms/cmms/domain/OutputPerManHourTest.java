package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.OutputPerManHourTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OutputPerManHourTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OutputPerManHour.class);
        OutputPerManHour outputPerManHour1 = getOutputPerManHourSample1();
        OutputPerManHour outputPerManHour2 = new OutputPerManHour();
        assertThat(outputPerManHour1).isNotEqualTo(outputPerManHour2);

        outputPerManHour2.setId(outputPerManHour1.getId());
        assertThat(outputPerManHour1).isEqualTo(outputPerManHour2);

        outputPerManHour2 = getOutputPerManHourSample2();
        assertThat(outputPerManHour1).isNotEqualTo(outputPerManHour2);
    }

    @Test
    void uomTest() {
        OutputPerManHour outputPerManHour = getOutputPerManHourRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        outputPerManHour.setUom(unitOfMeasureBack);
        assertThat(outputPerManHour.getUom()).isEqualTo(unitOfMeasureBack);

        outputPerManHour.uom(null);
        assertThat(outputPerManHour.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        OutputPerManHour outputPerManHour = getOutputPerManHourRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        outputPerManHour.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(outputPerManHour.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        outputPerManHour.dashboardSubTopic(null);
        assertThat(outputPerManHour.getDashboardSubTopic()).isNull();
    }
}

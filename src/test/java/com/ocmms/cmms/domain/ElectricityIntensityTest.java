package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.ElectricityIntensityTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ElectricityIntensityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ElectricityIntensity.class);
        ElectricityIntensity electricityIntensity1 = getElectricityIntensitySample1();
        ElectricityIntensity electricityIntensity2 = new ElectricityIntensity();
        assertThat(electricityIntensity1).isNotEqualTo(electricityIntensity2);

        electricityIntensity2.setId(electricityIntensity1.getId());
        assertThat(electricityIntensity1).isEqualTo(electricityIntensity2);

        electricityIntensity2 = getElectricityIntensitySample2();
        assertThat(electricityIntensity1).isNotEqualTo(electricityIntensity2);
    }

    @Test
    void plantSectionTest() {
        ElectricityIntensity electricityIntensity = getElectricityIntensityRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        electricityIntensity.setPlantSection(plantSectionBack);
        assertThat(electricityIntensity.getPlantSection()).isEqualTo(plantSectionBack);

        electricityIntensity.plantSection(null);
        assertThat(electricityIntensity.getPlantSection()).isNull();
    }

    @Test
    void uomTest() {
        ElectricityIntensity electricityIntensity = getElectricityIntensityRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        electricityIntensity.setUom(unitOfMeasureBack);
        assertThat(electricityIntensity.getUom()).isEqualTo(unitOfMeasureBack);

        electricityIntensity.uom(null);
        assertThat(electricityIntensity.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        ElectricityIntensity electricityIntensity = getElectricityIntensityRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        electricityIntensity.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(electricityIntensity.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        electricityIntensity.dashboardSubTopic(null);
        assertThat(electricityIntensity.getDashboardSubTopic()).isNull();
    }
}

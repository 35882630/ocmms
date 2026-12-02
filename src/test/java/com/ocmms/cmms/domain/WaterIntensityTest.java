package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static com.ocmms.cmms.domain.WaterIntensityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WaterIntensityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WaterIntensity.class);
        WaterIntensity waterIntensity1 = getWaterIntensitySample1();
        WaterIntensity waterIntensity2 = new WaterIntensity();
        assertThat(waterIntensity1).isNotEqualTo(waterIntensity2);

        waterIntensity2.setId(waterIntensity1.getId());
        assertThat(waterIntensity1).isEqualTo(waterIntensity2);

        waterIntensity2 = getWaterIntensitySample2();
        assertThat(waterIntensity1).isNotEqualTo(waterIntensity2);
    }

    @Test
    void plantSectionTest() {
        WaterIntensity waterIntensity = getWaterIntensityRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        waterIntensity.setPlantSection(plantSectionBack);
        assertThat(waterIntensity.getPlantSection()).isEqualTo(plantSectionBack);

        waterIntensity.plantSection(null);
        assertThat(waterIntensity.getPlantSection()).isNull();
    }

    @Test
    void uomTest() {
        WaterIntensity waterIntensity = getWaterIntensityRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        waterIntensity.setUom(unitOfMeasureBack);
        assertThat(waterIntensity.getUom()).isEqualTo(unitOfMeasureBack);

        waterIntensity.uom(null);
        assertThat(waterIntensity.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        WaterIntensity waterIntensity = getWaterIntensityRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        waterIntensity.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(waterIntensity.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        waterIntensity.dashboardSubTopic(null);
        assertThat(waterIntensity.getDashboardSubTopic()).isNull();
    }
}

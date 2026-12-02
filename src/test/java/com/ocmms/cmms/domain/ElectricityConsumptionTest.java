package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardSubTopicTestSamples.*;
import static com.ocmms.cmms.domain.ElectricityConsumptionTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static com.ocmms.cmms.domain.UtilityMeterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ElectricityConsumptionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ElectricityConsumption.class);
        ElectricityConsumption electricityConsumption1 = getElectricityConsumptionSample1();
        ElectricityConsumption electricityConsumption2 = new ElectricityConsumption();
        assertThat(electricityConsumption1).isNotEqualTo(electricityConsumption2);

        electricityConsumption2.setId(electricityConsumption1.getId());
        assertThat(electricityConsumption1).isEqualTo(electricityConsumption2);

        electricityConsumption2 = getElectricityConsumptionSample2();
        assertThat(electricityConsumption1).isNotEqualTo(electricityConsumption2);
    }

    @Test
    void meterTest() {
        ElectricityConsumption electricityConsumption = getElectricityConsumptionRandomSampleGenerator();
        UtilityMeter utilityMeterBack = getUtilityMeterRandomSampleGenerator();

        electricityConsumption.setMeter(utilityMeterBack);
        assertThat(electricityConsumption.getMeter()).isEqualTo(utilityMeterBack);

        electricityConsumption.meter(null);
        assertThat(electricityConsumption.getMeter()).isNull();
    }

    @Test
    void plantSectionTest() {
        ElectricityConsumption electricityConsumption = getElectricityConsumptionRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        electricityConsumption.setPlantSection(plantSectionBack);
        assertThat(electricityConsumption.getPlantSection()).isEqualTo(plantSectionBack);

        electricityConsumption.plantSection(null);
        assertThat(electricityConsumption.getPlantSection()).isNull();
    }

    @Test
    void uomTest() {
        ElectricityConsumption electricityConsumption = getElectricityConsumptionRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        electricityConsumption.setUom(unitOfMeasureBack);
        assertThat(electricityConsumption.getUom()).isEqualTo(unitOfMeasureBack);

        electricityConsumption.uom(null);
        assertThat(electricityConsumption.getUom()).isNull();
    }

    @Test
    void dashboardSubTopicTest() {
        ElectricityConsumption electricityConsumption = getElectricityConsumptionRandomSampleGenerator();
        DashboardSubTopic dashboardSubTopicBack = getDashboardSubTopicRandomSampleGenerator();

        electricityConsumption.setDashboardSubTopic(dashboardSubTopicBack);
        assertThat(electricityConsumption.getDashboardSubTopic()).isEqualTo(dashboardSubTopicBack);

        electricityConsumption.dashboardSubTopic(null);
        assertThat(electricityConsumption.getDashboardSubTopic()).isNull();
    }
}

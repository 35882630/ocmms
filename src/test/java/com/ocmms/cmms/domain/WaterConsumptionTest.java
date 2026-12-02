package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static com.ocmms.cmms.domain.UtilityMeterTestSamples.*;
import static com.ocmms.cmms.domain.WaterConsumptionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WaterConsumptionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WaterConsumption.class);
        WaterConsumption waterConsumption1 = getWaterConsumptionSample1();
        WaterConsumption waterConsumption2 = new WaterConsumption();
        assertThat(waterConsumption1).isNotEqualTo(waterConsumption2);

        waterConsumption2.setId(waterConsumption1.getId());
        assertThat(waterConsumption1).isEqualTo(waterConsumption2);

        waterConsumption2 = getWaterConsumptionSample2();
        assertThat(waterConsumption1).isNotEqualTo(waterConsumption2);
    }

    @Test
    void meterTest() {
        WaterConsumption waterConsumption = getWaterConsumptionRandomSampleGenerator();
        UtilityMeter utilityMeterBack = getUtilityMeterRandomSampleGenerator();

        waterConsumption.setMeter(utilityMeterBack);
        assertThat(waterConsumption.getMeter()).isEqualTo(utilityMeterBack);

        waterConsumption.meter(null);
        assertThat(waterConsumption.getMeter()).isNull();
    }

    @Test
    void unitTest() {
        WaterConsumption waterConsumption = getWaterConsumptionRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        waterConsumption.setUnit(unitOfMeasureBack);
        assertThat(waterConsumption.getUnit()).isEqualTo(unitOfMeasureBack);

        waterConsumption.unit(null);
        assertThat(waterConsumption.getUnit()).isNull();
    }
}

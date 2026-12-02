package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static com.ocmms.cmms.domain.UtilityMeterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UtilityMeterTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(UtilityMeter.class);
        UtilityMeter utilityMeter1 = getUtilityMeterSample1();
        UtilityMeter utilityMeter2 = new UtilityMeter();
        assertThat(utilityMeter1).isNotEqualTo(utilityMeter2);

        utilityMeter2.setId(utilityMeter1.getId());
        assertThat(utilityMeter1).isEqualTo(utilityMeter2);

        utilityMeter2 = getUtilityMeterSample2();
        assertThat(utilityMeter1).isNotEqualTo(utilityMeter2);
    }

    @Test
    void unitTest() {
        UtilityMeter utilityMeter = getUtilityMeterRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        utilityMeter.setUnit(unitOfMeasureBack);
        assertThat(utilityMeter.getUnit()).isEqualTo(unitOfMeasureBack);

        utilityMeter.unit(null);
        assertThat(utilityMeter.getUnit()).isNull();
    }

    @Test
    void plantSectionTest() {
        UtilityMeter utilityMeter = getUtilityMeterRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        utilityMeter.setPlantSection(plantSectionBack);
        assertThat(utilityMeter.getPlantSection()).isEqualTo(plantSectionBack);

        utilityMeter.plantSection(null);
        assertThat(utilityMeter.getPlantSection()).isNull();
    }

    @Test
    void functionalLocationTest() {
        UtilityMeter utilityMeter = getUtilityMeterRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        utilityMeter.setFunctionalLocation(functionalLocationBack);
        assertThat(utilityMeter.getFunctionalLocation()).isEqualTo(functionalLocationBack);

        utilityMeter.functionalLocation(null);
        assertThat(utilityMeter.getFunctionalLocation()).isNull();
    }
}

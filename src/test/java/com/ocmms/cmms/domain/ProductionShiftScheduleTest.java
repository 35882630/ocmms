package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.ProcessOrderTestSamples.*;
import static com.ocmms.cmms.domain.ProductionShiftScheduleTestSamples.*;
import static com.ocmms.cmms.domain.WorkShiftTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductionShiftScheduleTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductionShiftSchedule.class);
        ProductionShiftSchedule productionShiftSchedule1 = getProductionShiftScheduleSample1();
        ProductionShiftSchedule productionShiftSchedule2 = new ProductionShiftSchedule();
        assertThat(productionShiftSchedule1).isNotEqualTo(productionShiftSchedule2);

        productionShiftSchedule2.setId(productionShiftSchedule1.getId());
        assertThat(productionShiftSchedule1).isEqualTo(productionShiftSchedule2);

        productionShiftSchedule2 = getProductionShiftScheduleSample2();
        assertThat(productionShiftSchedule1).isNotEqualTo(productionShiftSchedule2);
    }

    @Test
    void workShiftTest() {
        ProductionShiftSchedule productionShiftSchedule = getProductionShiftScheduleRandomSampleGenerator();
        WorkShift workShiftBack = getWorkShiftRandomSampleGenerator();

        productionShiftSchedule.setWorkShift(workShiftBack);
        assertThat(productionShiftSchedule.getWorkShift()).isEqualTo(workShiftBack);

        productionShiftSchedule.workShift(null);
        assertThat(productionShiftSchedule.getWorkShift()).isNull();
    }

    @Test
    void plantSectionTest() {
        ProductionShiftSchedule productionShiftSchedule = getProductionShiftScheduleRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        productionShiftSchedule.setPlantSection(plantSectionBack);
        assertThat(productionShiftSchedule.getPlantSection()).isEqualTo(plantSectionBack);

        productionShiftSchedule.plantSection(null);
        assertThat(productionShiftSchedule.getPlantSection()).isNull();
    }

    @Test
    void processOrderTest() {
        ProductionShiftSchedule productionShiftSchedule = getProductionShiftScheduleRandomSampleGenerator();
        ProcessOrder processOrderBack = getProcessOrderRandomSampleGenerator();

        productionShiftSchedule.setProcessOrder(processOrderBack);
        assertThat(productionShiftSchedule.getProcessOrder()).isEqualTo(processOrderBack);

        productionShiftSchedule.processOrder(null);
        assertThat(productionShiftSchedule.getProcessOrder()).isNull();
    }
}

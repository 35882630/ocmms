package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.ProcessOrderTestSamples.*;
import static com.ocmms.cmms.domain.ProductionRecordTestSamples.*;
import static com.ocmms.cmms.domain.ProductionShiftScheduleTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductionRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductionRecord.class);
        ProductionRecord productionRecord1 = getProductionRecordSample1();
        ProductionRecord productionRecord2 = new ProductionRecord();
        assertThat(productionRecord1).isNotEqualTo(productionRecord2);

        productionRecord2.setId(productionRecord1.getId());
        assertThat(productionRecord1).isEqualTo(productionRecord2);

        productionRecord2 = getProductionRecordSample2();
        assertThat(productionRecord1).isNotEqualTo(productionRecord2);
    }

    @Test
    void productionShiftScheduleTest() {
        ProductionRecord productionRecord = getProductionRecordRandomSampleGenerator();
        ProductionShiftSchedule productionShiftScheduleBack = getProductionShiftScheduleRandomSampleGenerator();

        productionRecord.setProductionShiftSchedule(productionShiftScheduleBack);
        assertThat(productionRecord.getProductionShiftSchedule()).isEqualTo(productionShiftScheduleBack);

        productionRecord.productionShiftSchedule(null);
        assertThat(productionRecord.getProductionShiftSchedule()).isNull();
    }

    @Test
    void plantSectionTest() {
        ProductionRecord productionRecord = getProductionRecordRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        productionRecord.setPlantSection(plantSectionBack);
        assertThat(productionRecord.getPlantSection()).isEqualTo(plantSectionBack);

        productionRecord.plantSection(null);
        assertThat(productionRecord.getPlantSection()).isNull();
    }

    @Test
    void unitTest() {
        ProductionRecord productionRecord = getProductionRecordRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        productionRecord.setUnit(unitOfMeasureBack);
        assertThat(productionRecord.getUnit()).isEqualTo(unitOfMeasureBack);

        productionRecord.unit(null);
        assertThat(productionRecord.getUnit()).isNull();
    }

    @Test
    void processOrderTest() {
        ProductionRecord productionRecord = getProductionRecordRandomSampleGenerator();
        ProcessOrder processOrderBack = getProcessOrderRandomSampleGenerator();

        productionRecord.setProcessOrder(processOrderBack);
        assertThat(productionRecord.getProcessOrder()).isEqualTo(processOrderBack);

        productionRecord.processOrder(null);
        assertThat(productionRecord.getProcessOrder()).isNull();
    }
}

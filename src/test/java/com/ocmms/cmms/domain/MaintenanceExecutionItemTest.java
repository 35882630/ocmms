package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.InspectionStandardItemTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceExecutionItemTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceExecutionTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceStandardItemTestSamples.*;
import static com.ocmms.cmms.domain.OverhaulStandardStepTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaintenanceExecutionItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaintenanceExecutionItem.class);
        MaintenanceExecutionItem maintenanceExecutionItem1 = getMaintenanceExecutionItemSample1();
        MaintenanceExecutionItem maintenanceExecutionItem2 = new MaintenanceExecutionItem();
        assertThat(maintenanceExecutionItem1).isNotEqualTo(maintenanceExecutionItem2);

        maintenanceExecutionItem2.setId(maintenanceExecutionItem1.getId());
        assertThat(maintenanceExecutionItem1).isEqualTo(maintenanceExecutionItem2);

        maintenanceExecutionItem2 = getMaintenanceExecutionItemSample2();
        assertThat(maintenanceExecutionItem1).isNotEqualTo(maintenanceExecutionItem2);
    }

    @Test
    void executionTest() {
        MaintenanceExecutionItem maintenanceExecutionItem = getMaintenanceExecutionItemRandomSampleGenerator();
        MaintenanceExecution maintenanceExecutionBack = getMaintenanceExecutionRandomSampleGenerator();

        maintenanceExecutionItem.setExecution(maintenanceExecutionBack);
        assertThat(maintenanceExecutionItem.getExecution()).isEqualTo(maintenanceExecutionBack);

        maintenanceExecutionItem.execution(null);
        assertThat(maintenanceExecutionItem.getExecution()).isNull();
    }

    @Test
    void inspectionStandardItemTest() {
        MaintenanceExecutionItem maintenanceExecutionItem = getMaintenanceExecutionItemRandomSampleGenerator();
        InspectionStandardItem inspectionStandardItemBack = getInspectionStandardItemRandomSampleGenerator();

        maintenanceExecutionItem.setInspectionStandardItem(inspectionStandardItemBack);
        assertThat(maintenanceExecutionItem.getInspectionStandardItem()).isEqualTo(inspectionStandardItemBack);

        maintenanceExecutionItem.inspectionStandardItem(null);
        assertThat(maintenanceExecutionItem.getInspectionStandardItem()).isNull();
    }

    @Test
    void maintenanceStandardItemTest() {
        MaintenanceExecutionItem maintenanceExecutionItem = getMaintenanceExecutionItemRandomSampleGenerator();
        MaintenanceStandardItem maintenanceStandardItemBack = getMaintenanceStandardItemRandomSampleGenerator();

        maintenanceExecutionItem.setMaintenanceStandardItem(maintenanceStandardItemBack);
        assertThat(maintenanceExecutionItem.getMaintenanceStandardItem()).isEqualTo(maintenanceStandardItemBack);

        maintenanceExecutionItem.maintenanceStandardItem(null);
        assertThat(maintenanceExecutionItem.getMaintenanceStandardItem()).isNull();
    }

    @Test
    void overhaulStandardStepTest() {
        MaintenanceExecutionItem maintenanceExecutionItem = getMaintenanceExecutionItemRandomSampleGenerator();
        OverhaulStandardStep overhaulStandardStepBack = getOverhaulStandardStepRandomSampleGenerator();

        maintenanceExecutionItem.setOverhaulStandardStep(overhaulStandardStepBack);
        assertThat(maintenanceExecutionItem.getOverhaulStandardStep()).isEqualTo(overhaulStandardStepBack);

        maintenanceExecutionItem.overhaulStandardStep(null);
        assertThat(maintenanceExecutionItem.getOverhaulStandardStep()).isNull();
    }
}

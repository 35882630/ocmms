package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.OtDeviceTestSamples.*;
import static com.ocmms.cmms.domain.ProcessAlarmDefinitionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcessAlarmDefinitionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcessAlarmDefinition.class);
        ProcessAlarmDefinition processAlarmDefinition1 = getProcessAlarmDefinitionSample1();
        ProcessAlarmDefinition processAlarmDefinition2 = new ProcessAlarmDefinition();
        assertThat(processAlarmDefinition1).isNotEqualTo(processAlarmDefinition2);

        processAlarmDefinition2.setId(processAlarmDefinition1.getId());
        assertThat(processAlarmDefinition1).isEqualTo(processAlarmDefinition2);

        processAlarmDefinition2 = getProcessAlarmDefinitionSample2();
        assertThat(processAlarmDefinition1).isNotEqualTo(processAlarmDefinition2);
    }

    @Test
    void otDeviceTest() {
        ProcessAlarmDefinition processAlarmDefinition = getProcessAlarmDefinitionRandomSampleGenerator();
        OtDevice otDeviceBack = getOtDeviceRandomSampleGenerator();

        processAlarmDefinition.setOtDevice(otDeviceBack);
        assertThat(processAlarmDefinition.getOtDevice()).isEqualTo(otDeviceBack);

        processAlarmDefinition.otDevice(null);
        assertThat(processAlarmDefinition.getOtDevice()).isNull();
    }

    @Test
    void equipmentTest() {
        ProcessAlarmDefinition processAlarmDefinition = getProcessAlarmDefinitionRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        processAlarmDefinition.setEquipment(equipmentBack);
        assertThat(processAlarmDefinition.getEquipment()).isEqualTo(equipmentBack);

        processAlarmDefinition.equipment(null);
        assertThat(processAlarmDefinition.getEquipment()).isNull();
    }
}

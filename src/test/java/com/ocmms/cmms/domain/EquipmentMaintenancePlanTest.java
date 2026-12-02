package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentMaintenancePlanTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.InspectionStandardTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceConditionRuleTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceStandardTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OverhaulStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EquipmentMaintenancePlanTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EquipmentMaintenancePlan.class);
        EquipmentMaintenancePlan equipmentMaintenancePlan1 = getEquipmentMaintenancePlanSample1();
        EquipmentMaintenancePlan equipmentMaintenancePlan2 = new EquipmentMaintenancePlan();
        assertThat(equipmentMaintenancePlan1).isNotEqualTo(equipmentMaintenancePlan2);

        equipmentMaintenancePlan2.setId(equipmentMaintenancePlan1.getId());
        assertThat(equipmentMaintenancePlan1).isEqualTo(equipmentMaintenancePlan2);

        equipmentMaintenancePlan2 = getEquipmentMaintenancePlanSample2();
        assertThat(equipmentMaintenancePlan1).isNotEqualTo(equipmentMaintenancePlan2);
    }

    @Test
    void equipmentTest() {
        EquipmentMaintenancePlan equipmentMaintenancePlan = getEquipmentMaintenancePlanRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        equipmentMaintenancePlan.setEquipment(equipmentBack);
        assertThat(equipmentMaintenancePlan.getEquipment()).isEqualTo(equipmentBack);

        equipmentMaintenancePlan.equipment(null);
        assertThat(equipmentMaintenancePlan.getEquipment()).isNull();
    }

    @Test
    void inspectionStandardTest() {
        EquipmentMaintenancePlan equipmentMaintenancePlan = getEquipmentMaintenancePlanRandomSampleGenerator();
        InspectionStandard inspectionStandardBack = getInspectionStandardRandomSampleGenerator();

        equipmentMaintenancePlan.setInspectionStandard(inspectionStandardBack);
        assertThat(equipmentMaintenancePlan.getInspectionStandard()).isEqualTo(inspectionStandardBack);

        equipmentMaintenancePlan.inspectionStandard(null);
        assertThat(equipmentMaintenancePlan.getInspectionStandard()).isNull();
    }

    @Test
    void maintenanceStandardTest() {
        EquipmentMaintenancePlan equipmentMaintenancePlan = getEquipmentMaintenancePlanRandomSampleGenerator();
        MaintenanceStandard maintenanceStandardBack = getMaintenanceStandardRandomSampleGenerator();

        equipmentMaintenancePlan.setMaintenanceStandard(maintenanceStandardBack);
        assertThat(equipmentMaintenancePlan.getMaintenanceStandard()).isEqualTo(maintenanceStandardBack);

        equipmentMaintenancePlan.maintenanceStandard(null);
        assertThat(equipmentMaintenancePlan.getMaintenanceStandard()).isNull();
    }

    @Test
    void conditionRuleTest() {
        EquipmentMaintenancePlan equipmentMaintenancePlan = getEquipmentMaintenancePlanRandomSampleGenerator();
        MaintenanceConditionRule maintenanceConditionRuleBack = getMaintenanceConditionRuleRandomSampleGenerator();

        equipmentMaintenancePlan.setConditionRule(maintenanceConditionRuleBack);
        assertThat(equipmentMaintenancePlan.getConditionRule()).isEqualTo(maintenanceConditionRuleBack);

        equipmentMaintenancePlan.conditionRule(null);
        assertThat(equipmentMaintenancePlan.getConditionRule()).isNull();
    }

    @Test
    void overhaulStandardTest() {
        EquipmentMaintenancePlan equipmentMaintenancePlan = getEquipmentMaintenancePlanRandomSampleGenerator();
        OverhaulStandard overhaulStandardBack = getOverhaulStandardRandomSampleGenerator();

        equipmentMaintenancePlan.setOverhaulStandard(overhaulStandardBack);
        assertThat(equipmentMaintenancePlan.getOverhaulStandard()).isEqualTo(overhaulStandardBack);

        equipmentMaintenancePlan.overhaulStandard(null);
        assertThat(equipmentMaintenancePlan.getOverhaulStandard()).isNull();
    }

    @Test
    void assignedToTest() {
        EquipmentMaintenancePlan equipmentMaintenancePlan = getEquipmentMaintenancePlanRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        equipmentMaintenancePlan.setAssignedTo(organizationMemberBack);
        assertThat(equipmentMaintenancePlan.getAssignedTo()).isEqualTo(organizationMemberBack);

        equipmentMaintenancePlan.assignedTo(null);
        assertThat(equipmentMaintenancePlan.getAssignedTo()).isNull();
    }
}

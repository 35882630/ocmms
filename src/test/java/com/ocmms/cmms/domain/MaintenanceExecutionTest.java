package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentMaintenancePlanTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceExecutionTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaintenanceExecutionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaintenanceExecution.class);
        MaintenanceExecution maintenanceExecution1 = getMaintenanceExecutionSample1();
        MaintenanceExecution maintenanceExecution2 = new MaintenanceExecution();
        assertThat(maintenanceExecution1).isNotEqualTo(maintenanceExecution2);

        maintenanceExecution2.setId(maintenanceExecution1.getId());
        assertThat(maintenanceExecution1).isEqualTo(maintenanceExecution2);

        maintenanceExecution2 = getMaintenanceExecutionSample2();
        assertThat(maintenanceExecution1).isNotEqualTo(maintenanceExecution2);
    }

    @Test
    void planTest() {
        MaintenanceExecution maintenanceExecution = getMaintenanceExecutionRandomSampleGenerator();
        EquipmentMaintenancePlan equipmentMaintenancePlanBack = getEquipmentMaintenancePlanRandomSampleGenerator();

        maintenanceExecution.setPlan(equipmentMaintenancePlanBack);
        assertThat(maintenanceExecution.getPlan()).isEqualTo(equipmentMaintenancePlanBack);

        maintenanceExecution.plan(null);
        assertThat(maintenanceExecution.getPlan()).isNull();
    }

    @Test
    void executedByTest() {
        MaintenanceExecution maintenanceExecution = getMaintenanceExecutionRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        maintenanceExecution.setExecutedBy(organizationMemberBack);
        assertThat(maintenanceExecution.getExecutedBy()).isEqualTo(organizationMemberBack);

        maintenanceExecution.executedBy(null);
        assertThat(maintenanceExecution.getExecutedBy()).isNull();
    }
}

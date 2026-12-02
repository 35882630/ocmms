package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProjectResourceAllocationTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTaskTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectResourceAllocationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectResourceAllocation.class);
        ProjectResourceAllocation projectResourceAllocation1 = getProjectResourceAllocationSample1();
        ProjectResourceAllocation projectResourceAllocation2 = new ProjectResourceAllocation();
        assertThat(projectResourceAllocation1).isNotEqualTo(projectResourceAllocation2);

        projectResourceAllocation2.setId(projectResourceAllocation1.getId());
        assertThat(projectResourceAllocation1).isEqualTo(projectResourceAllocation2);

        projectResourceAllocation2 = getProjectResourceAllocationSample2();
        assertThat(projectResourceAllocation1).isNotEqualTo(projectResourceAllocation2);
    }

    @Test
    void projectTest() {
        ProjectResourceAllocation projectResourceAllocation = getProjectResourceAllocationRandomSampleGenerator();
        Project projectBack = getProjectRandomSampleGenerator();

        projectResourceAllocation.setProject(projectBack);
        assertThat(projectResourceAllocation.getProject()).isEqualTo(projectBack);

        projectResourceAllocation.project(null);
        assertThat(projectResourceAllocation.getProject()).isNull();
    }

    @Test
    void projectTaskTest() {
        ProjectResourceAllocation projectResourceAllocation = getProjectResourceAllocationRandomSampleGenerator();
        ProjectTask projectTaskBack = getProjectTaskRandomSampleGenerator();

        projectResourceAllocation.setProjectTask(projectTaskBack);
        assertThat(projectResourceAllocation.getProjectTask()).isEqualTo(projectTaskBack);

        projectResourceAllocation.projectTask(null);
        assertThat(projectResourceAllocation.getProjectTask()).isNull();
    }

    @Test
    void memberTest() {
        ProjectResourceAllocation projectResourceAllocation = getProjectResourceAllocationRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        projectResourceAllocation.setMember(organizationMemberBack);
        assertThat(projectResourceAllocation.getMember()).isEqualTo(organizationMemberBack);

        projectResourceAllocation.member(null);
        assertThat(projectResourceAllocation.getMember()).isNull();
    }

    @Test
    void equipmentTest() {
        ProjectResourceAllocation projectResourceAllocation = getProjectResourceAllocationRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        projectResourceAllocation.setEquipment(equipmentBack);
        assertThat(projectResourceAllocation.getEquipment()).isEqualTo(equipmentBack);

        projectResourceAllocation.equipment(null);
        assertThat(projectResourceAllocation.getEquipment()).isNull();
    }

    @Test
    void materialInventoryTest() {
        ProjectResourceAllocation projectResourceAllocation = getProjectResourceAllocationRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        projectResourceAllocation.setMaterialInventory(materialInventoryBack);
        assertThat(projectResourceAllocation.getMaterialInventory()).isEqualTo(materialInventoryBack);

        projectResourceAllocation.materialInventory(null);
        assertThat(projectResourceAllocation.getMaterialInventory()).isNull();
    }
}

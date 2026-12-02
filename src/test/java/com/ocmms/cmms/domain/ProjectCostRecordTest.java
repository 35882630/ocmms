package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.CurrencyTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProjectCostRecordTestSamples.*;
import static com.ocmms.cmms.domain.ProjectResourceAllocationTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTaskTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectCostRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectCostRecord.class);
        ProjectCostRecord projectCostRecord1 = getProjectCostRecordSample1();
        ProjectCostRecord projectCostRecord2 = new ProjectCostRecord();
        assertThat(projectCostRecord1).isNotEqualTo(projectCostRecord2);

        projectCostRecord2.setId(projectCostRecord1.getId());
        assertThat(projectCostRecord1).isEqualTo(projectCostRecord2);

        projectCostRecord2 = getProjectCostRecordSample2();
        assertThat(projectCostRecord1).isNotEqualTo(projectCostRecord2);
    }

    @Test
    void projectTest() {
        ProjectCostRecord projectCostRecord = getProjectCostRecordRandomSampleGenerator();
        Project projectBack = getProjectRandomSampleGenerator();

        projectCostRecord.setProject(projectBack);
        assertThat(projectCostRecord.getProject()).isEqualTo(projectBack);

        projectCostRecord.project(null);
        assertThat(projectCostRecord.getProject()).isNull();
    }

    @Test
    void projectTaskTest() {
        ProjectCostRecord projectCostRecord = getProjectCostRecordRandomSampleGenerator();
        ProjectTask projectTaskBack = getProjectTaskRandomSampleGenerator();

        projectCostRecord.setProjectTask(projectTaskBack);
        assertThat(projectCostRecord.getProjectTask()).isEqualTo(projectTaskBack);

        projectCostRecord.projectTask(null);
        assertThat(projectCostRecord.getProjectTask()).isNull();
    }

    @Test
    void resourceAllocationTest() {
        ProjectCostRecord projectCostRecord = getProjectCostRecordRandomSampleGenerator();
        ProjectResourceAllocation projectResourceAllocationBack = getProjectResourceAllocationRandomSampleGenerator();

        projectCostRecord.setResourceAllocation(projectResourceAllocationBack);
        assertThat(projectCostRecord.getResourceAllocation()).isEqualTo(projectResourceAllocationBack);

        projectCostRecord.resourceAllocation(null);
        assertThat(projectCostRecord.getResourceAllocation()).isNull();
    }

    @Test
    void currencyTest() {
        ProjectCostRecord projectCostRecord = getProjectCostRecordRandomSampleGenerator();
        Currency currencyBack = getCurrencyRandomSampleGenerator();

        projectCostRecord.setCurrency(currencyBack);
        assertThat(projectCostRecord.getCurrency()).isEqualTo(currencyBack);

        projectCostRecord.currency(null);
        assertThat(projectCostRecord.getCurrency()).isNull();
    }

    @Test
    void approvedByTest() {
        ProjectCostRecord projectCostRecord = getProjectCostRecordRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        projectCostRecord.setApprovedBy(organizationMemberBack);
        assertThat(projectCostRecord.getApprovedBy()).isEqualTo(organizationMemberBack);

        projectCostRecord.approvedBy(null);
        assertThat(projectCostRecord.getApprovedBy()).isNull();
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProjectExecutionRecordTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTaskTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectExecutionRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectExecutionRecord.class);
        ProjectExecutionRecord projectExecutionRecord1 = getProjectExecutionRecordSample1();
        ProjectExecutionRecord projectExecutionRecord2 = new ProjectExecutionRecord();
        assertThat(projectExecutionRecord1).isNotEqualTo(projectExecutionRecord2);

        projectExecutionRecord2.setId(projectExecutionRecord1.getId());
        assertThat(projectExecutionRecord1).isEqualTo(projectExecutionRecord2);

        projectExecutionRecord2 = getProjectExecutionRecordSample2();
        assertThat(projectExecutionRecord1).isNotEqualTo(projectExecutionRecord2);
    }

    @Test
    void projectTaskTest() {
        ProjectExecutionRecord projectExecutionRecord = getProjectExecutionRecordRandomSampleGenerator();
        ProjectTask projectTaskBack = getProjectTaskRandomSampleGenerator();

        projectExecutionRecord.setProjectTask(projectTaskBack);
        assertThat(projectExecutionRecord.getProjectTask()).isEqualTo(projectTaskBack);

        projectExecutionRecord.projectTask(null);
        assertThat(projectExecutionRecord.getProjectTask()).isNull();
    }

    @Test
    void recordedByTest() {
        ProjectExecutionRecord projectExecutionRecord = getProjectExecutionRecordRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        projectExecutionRecord.setRecordedBy(organizationMemberBack);
        assertThat(projectExecutionRecord.getRecordedBy()).isEqualTo(organizationMemberBack);

        projectExecutionRecord.recordedBy(null);
        assertThat(projectExecutionRecord.getRecordedBy()).isNull();
    }
}

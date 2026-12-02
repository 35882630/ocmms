package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProjectSummaryTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectSummaryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectSummary.class);
        ProjectSummary projectSummary1 = getProjectSummarySample1();
        ProjectSummary projectSummary2 = new ProjectSummary();
        assertThat(projectSummary1).isNotEqualTo(projectSummary2);

        projectSummary2.setId(projectSummary1.getId());
        assertThat(projectSummary1).isEqualTo(projectSummary2);

        projectSummary2 = getProjectSummarySample2();
        assertThat(projectSummary1).isNotEqualTo(projectSummary2);
    }

    @Test
    void projectTest() {
        ProjectSummary projectSummary = getProjectSummaryRandomSampleGenerator();
        Project projectBack = getProjectRandomSampleGenerator();

        projectSummary.setProject(projectBack);
        assertThat(projectSummary.getProject()).isEqualTo(projectBack);

        projectSummary.project(null);
        assertThat(projectSummary.getProject()).isNull();
    }

    @Test
    void reportedByTest() {
        ProjectSummary projectSummary = getProjectSummaryRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        projectSummary.setReportedBy(organizationMemberBack);
        assertThat(projectSummary.getReportedBy()).isEqualTo(organizationMemberBack);

        projectSummary.reportedBy(null);
        assertThat(projectSummary.getReportedBy()).isNull();
    }
}

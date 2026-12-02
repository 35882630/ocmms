package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProjectPlanTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectPlanTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectPlan.class);
        ProjectPlan projectPlan1 = getProjectPlanSample1();
        ProjectPlan projectPlan2 = new ProjectPlan();
        assertThat(projectPlan1).isNotEqualTo(projectPlan2);

        projectPlan2.setId(projectPlan1.getId());
        assertThat(projectPlan1).isEqualTo(projectPlan2);

        projectPlan2 = getProjectPlanSample2();
        assertThat(projectPlan1).isNotEqualTo(projectPlan2);
    }

    @Test
    void projectTest() {
        ProjectPlan projectPlan = getProjectPlanRandomSampleGenerator();
        Project projectBack = getProjectRandomSampleGenerator();

        projectPlan.setProject(projectBack);
        assertThat(projectPlan.getProject()).isEqualTo(projectBack);

        projectPlan.project(null);
        assertThat(projectPlan.getProject()).isNull();
    }

    @Test
    void approvedByTest() {
        ProjectPlan projectPlan = getProjectPlanRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        projectPlan.setApprovedBy(organizationMemberBack);
        assertThat(projectPlan.getApprovedBy()).isEqualTo(organizationMemberBack);

        projectPlan.approvedBy(null);
        assertThat(projectPlan.getApprovedBy()).isNull();
    }
}

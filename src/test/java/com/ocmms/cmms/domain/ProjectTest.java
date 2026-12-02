package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Project.class);
        Project project1 = getProjectSample1();
        Project project2 = new Project();
        assertThat(project1).isNotEqualTo(project2);

        project2.setId(project1.getId());
        assertThat(project1).isEqualTo(project2);

        project2 = getProjectSample2();
        assertThat(project1).isNotEqualTo(project2);
    }

    @Test
    void managerTest() {
        Project project = getProjectRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        project.setManager(organizationMemberBack);
        assertThat(project.getManager()).isEqualTo(organizationMemberBack);

        project.manager(null);
        assertThat(project.getManager()).isNull();
    }

    @Test
    void sponsorTest() {
        Project project = getProjectRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        project.setSponsor(organizationMemberBack);
        assertThat(project.getSponsor()).isEqualTo(organizationMemberBack);

        project.sponsor(null);
        assertThat(project.getSponsor()).isNull();
    }

    @Test
    void customerTest() {
        Project project = getProjectRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        project.setCustomer(organizationBack);
        assertThat(project.getCustomer()).isEqualTo(organizationBack);

        project.customer(null);
        assertThat(project.getCustomer()).isNull();
    }
}

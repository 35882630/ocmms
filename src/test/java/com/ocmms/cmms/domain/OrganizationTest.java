package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class OrganizationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Organization.class);
        Organization organization1 = getOrganizationSample1();
        Organization organization2 = new Organization();
        assertThat(organization1).isNotEqualTo(organization2);

        organization2.setId(organization1.getId());
        assertThat(organization1).isEqualTo(organization2);

        organization2 = getOrganizationSample2();
        assertThat(organization1).isNotEqualTo(organization2);
    }

    @Test
    void parentOrganizationTest() {
        Organization organization = getOrganizationRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        organization.setParentOrganization(organizationBack);
        assertThat(organization.getParentOrganization()).isEqualTo(organizationBack);

        organization.parentOrganization(null);
        assertThat(organization.getParentOrganization()).isNull();
    }

    @Test
    void childOrganizationsTest() {
        Organization organization = getOrganizationRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        organization.addChildOrganizations(organizationBack);
        assertThat(organization.getChildOrganizationses()).containsOnly(organizationBack);
        assertThat(organizationBack.getParentOrganization()).isEqualTo(organization);

        organization.removeChildOrganizations(organizationBack);
        assertThat(organization.getChildOrganizationses()).doesNotContain(organizationBack);
        assertThat(organizationBack.getParentOrganization()).isNull();

        organization.childOrganizationses(new HashSet<>(Set.of(organizationBack)));
        assertThat(organization.getChildOrganizationses()).containsOnly(organizationBack);
        assertThat(organizationBack.getParentOrganization()).isEqualTo(organization);

        organization.setChildOrganizationses(new HashSet<>());
        assertThat(organization.getChildOrganizationses()).doesNotContain(organizationBack);
        assertThat(organizationBack.getParentOrganization()).isNull();
    }
}

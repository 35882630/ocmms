package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrganizationMemberTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrganizationMember.class);
        OrganizationMember organizationMember1 = getOrganizationMemberSample1();
        OrganizationMember organizationMember2 = new OrganizationMember();
        assertThat(organizationMember1).isNotEqualTo(organizationMember2);

        organizationMember2.setId(organizationMember1.getId());
        assertThat(organizationMember1).isEqualTo(organizationMember2);

        organizationMember2 = getOrganizationMemberSample2();
        assertThat(organizationMember1).isNotEqualTo(organizationMember2);
    }

    @Test
    void organizationTest() {
        OrganizationMember organizationMember = getOrganizationMemberRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        organizationMember.setOrganization(organizationBack);
        assertThat(organizationMember.getOrganization()).isEqualTo(organizationBack);

        organizationMember.organization(null);
        assertThat(organizationMember.getOrganization()).isNull();
    }
}

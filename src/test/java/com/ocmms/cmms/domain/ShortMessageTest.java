package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ShortMessageTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ShortMessageTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ShortMessage.class);
        ShortMessage shortMessage1 = getShortMessageSample1();
        ShortMessage shortMessage2 = new ShortMessage();
        assertThat(shortMessage1).isNotEqualTo(shortMessage2);

        shortMessage2.setId(shortMessage1.getId());
        assertThat(shortMessage1).isEqualTo(shortMessage2);

        shortMessage2 = getShortMessageSample2();
        assertThat(shortMessage1).isNotEqualTo(shortMessage2);
    }

    @Test
    void submitterTest() {
        ShortMessage shortMessage = getShortMessageRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        shortMessage.setSubmitter(organizationMemberBack);
        assertThat(shortMessage.getSubmitter()).isEqualTo(organizationMemberBack);

        shortMessage.submitter(null);
        assertThat(shortMessage.getSubmitter()).isNull();
    }

    @Test
    void approverTest() {
        ShortMessage shortMessage = getShortMessageRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        shortMessage.setApprover(organizationMemberBack);
        assertThat(shortMessage.getApprover()).isEqualTo(organizationMemberBack);

        shortMessage.approver(null);
        assertThat(shortMessage.getApprover()).isNull();
    }
}

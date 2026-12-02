package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitApprovalTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitApprovalTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitApproval.class);
        WorkPermitApproval workPermitApproval1 = getWorkPermitApprovalSample1();
        WorkPermitApproval workPermitApproval2 = new WorkPermitApproval();
        assertThat(workPermitApproval1).isNotEqualTo(workPermitApproval2);

        workPermitApproval2.setId(workPermitApproval1.getId());
        assertThat(workPermitApproval1).isEqualTo(workPermitApproval2);

        workPermitApproval2 = getWorkPermitApprovalSample2();
        assertThat(workPermitApproval1).isNotEqualTo(workPermitApproval2);
    }

    @Test
    void workPermitTest() {
        WorkPermitApproval workPermitApproval = getWorkPermitApprovalRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        workPermitApproval.setWorkPermit(workPermitBack);
        assertThat(workPermitApproval.getWorkPermit()).isEqualTo(workPermitBack);

        workPermitApproval.workPermit(null);
        assertThat(workPermitApproval.getWorkPermit()).isNull();
    }

    @Test
    void reviewerTest() {
        WorkPermitApproval workPermitApproval = getWorkPermitApprovalRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workPermitApproval.setReviewer(organizationMemberBack);
        assertThat(workPermitApproval.getReviewer()).isEqualTo(organizationMemberBack);

        workPermitApproval.reviewer(null);
        assertThat(workPermitApproval.getReviewer()).isNull();
    }

    @Test
    void actionByTest() {
        WorkPermitApproval workPermitApproval = getWorkPermitApprovalRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workPermitApproval.setActionBy(organizationMemberBack);
        assertThat(workPermitApproval.getActionBy()).isEqualTo(organizationMemberBack);

        workPermitApproval.actionBy(null);
        assertThat(workPermitApproval.getActionBy()).isNull();
    }
}

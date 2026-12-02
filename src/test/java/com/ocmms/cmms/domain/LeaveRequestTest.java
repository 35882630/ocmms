package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LeaveRequestTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LeaveRequestTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LeaveRequest.class);
        LeaveRequest leaveRequest1 = getLeaveRequestSample1();
        LeaveRequest leaveRequest2 = new LeaveRequest();
        assertThat(leaveRequest1).isNotEqualTo(leaveRequest2);

        leaveRequest2.setId(leaveRequest1.getId());
        assertThat(leaveRequest1).isEqualTo(leaveRequest2);

        leaveRequest2 = getLeaveRequestSample2();
        assertThat(leaveRequest1).isNotEqualTo(leaveRequest2);
    }

    @Test
    void requestorTest() {
        LeaveRequest leaveRequest = getLeaveRequestRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        leaveRequest.setRequestor(organizationMemberBack);
        assertThat(leaveRequest.getRequestor()).isEqualTo(organizationMemberBack);

        leaveRequest.requestor(null);
        assertThat(leaveRequest.getRequestor()).isNull();
    }

    @Test
    void approverTest() {
        LeaveRequest leaveRequest = getLeaveRequestRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        leaveRequest.setApprover(organizationMemberBack);
        assertThat(leaveRequest.getApprover()).isEqualTo(organizationMemberBack);

        leaveRequest.approver(null);
        assertThat(leaveRequest.getApprover()).isNull();
    }
}

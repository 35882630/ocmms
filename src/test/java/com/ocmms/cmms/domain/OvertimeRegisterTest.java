package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OvertimeRegisterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OvertimeRegisterTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OvertimeRegister.class);
        OvertimeRegister overtimeRegister1 = getOvertimeRegisterSample1();
        OvertimeRegister overtimeRegister2 = new OvertimeRegister();
        assertThat(overtimeRegister1).isNotEqualTo(overtimeRegister2);

        overtimeRegister2.setId(overtimeRegister1.getId());
        assertThat(overtimeRegister1).isEqualTo(overtimeRegister2);

        overtimeRegister2 = getOvertimeRegisterSample2();
        assertThat(overtimeRegister1).isNotEqualTo(overtimeRegister2);
    }

    @Test
    void requesterTest() {
        OvertimeRegister overtimeRegister = getOvertimeRegisterRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        overtimeRegister.setRequester(organizationMemberBack);
        assertThat(overtimeRegister.getRequester()).isEqualTo(organizationMemberBack);

        overtimeRegister.requester(null);
        assertThat(overtimeRegister.getRequester()).isNull();
    }

    @Test
    void approvedByTest() {
        OvertimeRegister overtimeRegister = getOvertimeRegisterRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        overtimeRegister.setApprovedBy(organizationMemberBack);
        assertThat(overtimeRegister.getApprovedBy()).isEqualTo(organizationMemberBack);

        overtimeRegister.approvedBy(null);
        assertThat(overtimeRegister.getApprovedBy()).isNull();
    }

    @Test
    void confirmedByTest() {
        OvertimeRegister overtimeRegister = getOvertimeRegisterRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        overtimeRegister.setConfirmedBy(organizationMemberBack);
        assertThat(overtimeRegister.getConfirmedBy()).isEqualTo(organizationMemberBack);

        overtimeRegister.confirmedBy(null);
        assertThat(overtimeRegister.getConfirmedBy()).isNull();
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.PpeTypeTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitPpeTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitPpeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitPpe.class);
        WorkPermitPpe workPermitPpe1 = getWorkPermitPpeSample1();
        WorkPermitPpe workPermitPpe2 = new WorkPermitPpe();
        assertThat(workPermitPpe1).isNotEqualTo(workPermitPpe2);

        workPermitPpe2.setId(workPermitPpe1.getId());
        assertThat(workPermitPpe1).isEqualTo(workPermitPpe2);

        workPermitPpe2 = getWorkPermitPpeSample2();
        assertThat(workPermitPpe1).isNotEqualTo(workPermitPpe2);
    }

    @Test
    void workPermitTest() {
        WorkPermitPpe workPermitPpe = getWorkPermitPpeRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        workPermitPpe.setWorkPermit(workPermitBack);
        assertThat(workPermitPpe.getWorkPermit()).isEqualTo(workPermitBack);

        workPermitPpe.workPermit(null);
        assertThat(workPermitPpe.getWorkPermit()).isNull();
    }

    @Test
    void ppeTypeTest() {
        WorkPermitPpe workPermitPpe = getWorkPermitPpeRandomSampleGenerator();
        PpeType ppeTypeBack = getPpeTypeRandomSampleGenerator();

        workPermitPpe.setPpeType(ppeTypeBack);
        assertThat(workPermitPpe.getPpeType()).isEqualTo(ppeTypeBack);

        workPermitPpe.ppeType(null);
        assertThat(workPermitPpe.getPpeType()).isNull();
    }

    @Test
    void verifiedByTest() {
        WorkPermitPpe workPermitPpe = getWorkPermitPpeRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workPermitPpe.setVerifiedBy(organizationMemberBack);
        assertThat(workPermitPpe.getVerifiedBy()).isEqualTo(organizationMemberBack);

        workPermitPpe.verifiedBy(null);
        assertThat(workPermitPpe.getVerifiedBy()).isNull();
    }
}

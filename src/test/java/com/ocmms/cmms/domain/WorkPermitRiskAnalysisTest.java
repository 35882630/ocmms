package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitRiskAnalysisTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitRiskAnalysisTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitRiskAnalysis.class);
        WorkPermitRiskAnalysis workPermitRiskAnalysis1 = getWorkPermitRiskAnalysisSample1();
        WorkPermitRiskAnalysis workPermitRiskAnalysis2 = new WorkPermitRiskAnalysis();
        assertThat(workPermitRiskAnalysis1).isNotEqualTo(workPermitRiskAnalysis2);

        workPermitRiskAnalysis2.setId(workPermitRiskAnalysis1.getId());
        assertThat(workPermitRiskAnalysis1).isEqualTo(workPermitRiskAnalysis2);

        workPermitRiskAnalysis2 = getWorkPermitRiskAnalysisSample2();
        assertThat(workPermitRiskAnalysis1).isNotEqualTo(workPermitRiskAnalysis2);
    }

    @Test
    void workPermitTest() {
        WorkPermitRiskAnalysis workPermitRiskAnalysis = getWorkPermitRiskAnalysisRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        workPermitRiskAnalysis.setWorkPermit(workPermitBack);
        assertThat(workPermitRiskAnalysis.getWorkPermit()).isEqualTo(workPermitBack);

        workPermitRiskAnalysis.workPermit(null);
        assertThat(workPermitRiskAnalysis.getWorkPermit()).isNull();
    }

    @Test
    void assessedByTest() {
        WorkPermitRiskAnalysis workPermitRiskAnalysis = getWorkPermitRiskAnalysisRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workPermitRiskAnalysis.setAssessedBy(organizationMemberBack);
        assertThat(workPermitRiskAnalysis.getAssessedBy()).isEqualTo(organizationMemberBack);

        workPermitRiskAnalysis.assessedBy(null);
        assertThat(workPermitRiskAnalysis.getAssessedBy()).isNull();
    }
}

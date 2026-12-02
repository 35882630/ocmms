package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitRiskAnalysisDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitRiskAnalysisDTO.class);
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO1 = new WorkPermitRiskAnalysisDTO();
        workPermitRiskAnalysisDTO1.setId(1L);
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO2 = new WorkPermitRiskAnalysisDTO();
        assertThat(workPermitRiskAnalysisDTO1).isNotEqualTo(workPermitRiskAnalysisDTO2);
        workPermitRiskAnalysisDTO2.setId(workPermitRiskAnalysisDTO1.getId());
        assertThat(workPermitRiskAnalysisDTO1).isEqualTo(workPermitRiskAnalysisDTO2);
        workPermitRiskAnalysisDTO2.setId(2L);
        assertThat(workPermitRiskAnalysisDTO1).isNotEqualTo(workPermitRiskAnalysisDTO2);
        workPermitRiskAnalysisDTO1.setId(null);
        assertThat(workPermitRiskAnalysisDTO1).isNotEqualTo(workPermitRiskAnalysisDTO2);
    }
}

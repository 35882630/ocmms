package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitApprovalDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitApprovalDTO.class);
        WorkPermitApprovalDTO workPermitApprovalDTO1 = new WorkPermitApprovalDTO();
        workPermitApprovalDTO1.setId(1L);
        WorkPermitApprovalDTO workPermitApprovalDTO2 = new WorkPermitApprovalDTO();
        assertThat(workPermitApprovalDTO1).isNotEqualTo(workPermitApprovalDTO2);
        workPermitApprovalDTO2.setId(workPermitApprovalDTO1.getId());
        assertThat(workPermitApprovalDTO1).isEqualTo(workPermitApprovalDTO2);
        workPermitApprovalDTO2.setId(2L);
        assertThat(workPermitApprovalDTO1).isNotEqualTo(workPermitApprovalDTO2);
        workPermitApprovalDTO1.setId(null);
        assertThat(workPermitApprovalDTO1).isNotEqualTo(workPermitApprovalDTO2);
    }
}

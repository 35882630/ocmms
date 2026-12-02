package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitPpeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitPpeDTO.class);
        WorkPermitPpeDTO workPermitPpeDTO1 = new WorkPermitPpeDTO();
        workPermitPpeDTO1.setId(1L);
        WorkPermitPpeDTO workPermitPpeDTO2 = new WorkPermitPpeDTO();
        assertThat(workPermitPpeDTO1).isNotEqualTo(workPermitPpeDTO2);
        workPermitPpeDTO2.setId(workPermitPpeDTO1.getId());
        assertThat(workPermitPpeDTO1).isEqualTo(workPermitPpeDTO2);
        workPermitPpeDTO2.setId(2L);
        assertThat(workPermitPpeDTO1).isNotEqualTo(workPermitPpeDTO2);
        workPermitPpeDTO1.setId(null);
        assertThat(workPermitPpeDTO1).isNotEqualTo(workPermitPpeDTO2);
    }
}

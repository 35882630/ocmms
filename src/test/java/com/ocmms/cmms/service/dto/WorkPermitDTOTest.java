package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermitDTO.class);
        WorkPermitDTO workPermitDTO1 = new WorkPermitDTO();
        workPermitDTO1.setId(1L);
        WorkPermitDTO workPermitDTO2 = new WorkPermitDTO();
        assertThat(workPermitDTO1).isNotEqualTo(workPermitDTO2);
        workPermitDTO2.setId(workPermitDTO1.getId());
        assertThat(workPermitDTO1).isEqualTo(workPermitDTO2);
        workPermitDTO2.setId(2L);
        assertThat(workPermitDTO1).isNotEqualTo(workPermitDTO2);
        workPermitDTO1.setId(null);
        assertThat(workPermitDTO1).isNotEqualTo(workPermitDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkAtHeightPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkAtHeightPermitDTO.class);
        WorkAtHeightPermitDTO workAtHeightPermitDTO1 = new WorkAtHeightPermitDTO();
        workAtHeightPermitDTO1.setId(1L);
        WorkAtHeightPermitDTO workAtHeightPermitDTO2 = new WorkAtHeightPermitDTO();
        assertThat(workAtHeightPermitDTO1).isNotEqualTo(workAtHeightPermitDTO2);
        workAtHeightPermitDTO2.setId(workAtHeightPermitDTO1.getId());
        assertThat(workAtHeightPermitDTO1).isEqualTo(workAtHeightPermitDTO2);
        workAtHeightPermitDTO2.setId(2L);
        assertThat(workAtHeightPermitDTO1).isNotEqualTo(workAtHeightPermitDTO2);
        workAtHeightPermitDTO1.setId(null);
        assertThat(workAtHeightPermitDTO1).isNotEqualTo(workAtHeightPermitDTO2);
    }
}

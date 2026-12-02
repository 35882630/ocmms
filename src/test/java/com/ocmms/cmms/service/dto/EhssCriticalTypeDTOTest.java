package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EhssCriticalTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EhssCriticalTypeDTO.class);
        EhssCriticalTypeDTO ehssCriticalTypeDTO1 = new EhssCriticalTypeDTO();
        ehssCriticalTypeDTO1.setId(1L);
        EhssCriticalTypeDTO ehssCriticalTypeDTO2 = new EhssCriticalTypeDTO();
        assertThat(ehssCriticalTypeDTO1).isNotEqualTo(ehssCriticalTypeDTO2);
        ehssCriticalTypeDTO2.setId(ehssCriticalTypeDTO1.getId());
        assertThat(ehssCriticalTypeDTO1).isEqualTo(ehssCriticalTypeDTO2);
        ehssCriticalTypeDTO2.setId(2L);
        assertThat(ehssCriticalTypeDTO1).isNotEqualTo(ehssCriticalTypeDTO2);
        ehssCriticalTypeDTO1.setId(null);
        assertThat(ehssCriticalTypeDTO1).isNotEqualTo(ehssCriticalTypeDTO2);
    }
}

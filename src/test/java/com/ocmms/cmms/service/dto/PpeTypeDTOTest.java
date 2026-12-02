package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PpeTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PpeTypeDTO.class);
        PpeTypeDTO ppeTypeDTO1 = new PpeTypeDTO();
        ppeTypeDTO1.setId(1L);
        PpeTypeDTO ppeTypeDTO2 = new PpeTypeDTO();
        assertThat(ppeTypeDTO1).isNotEqualTo(ppeTypeDTO2);
        ppeTypeDTO2.setId(ppeTypeDTO1.getId());
        assertThat(ppeTypeDTO1).isEqualTo(ppeTypeDTO2);
        ppeTypeDTO2.setId(2L);
        assertThat(ppeTypeDTO1).isNotEqualTo(ppeTypeDTO2);
        ppeTypeDTO1.setId(null);
        assertThat(ppeTypeDTO1).isNotEqualTo(ppeTypeDTO2);
    }
}

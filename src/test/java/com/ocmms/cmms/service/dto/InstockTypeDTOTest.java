package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InstockTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(InstockTypeDTO.class);
        InstockTypeDTO instockTypeDTO1 = new InstockTypeDTO();
        instockTypeDTO1.setId(1L);
        InstockTypeDTO instockTypeDTO2 = new InstockTypeDTO();
        assertThat(instockTypeDTO1).isNotEqualTo(instockTypeDTO2);
        instockTypeDTO2.setId(instockTypeDTO1.getId());
        assertThat(instockTypeDTO1).isEqualTo(instockTypeDTO2);
        instockTypeDTO2.setId(2L);
        assertThat(instockTypeDTO1).isNotEqualTo(instockTypeDTO2);
        instockTypeDTO1.setId(null);
        assertThat(instockTypeDTO1).isNotEqualTo(instockTypeDTO2);
    }
}

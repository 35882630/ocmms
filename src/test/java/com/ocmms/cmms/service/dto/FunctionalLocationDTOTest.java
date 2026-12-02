package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FunctionalLocationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FunctionalLocationDTO.class);
        FunctionalLocationDTO functionalLocationDTO1 = new FunctionalLocationDTO();
        functionalLocationDTO1.setId(1L);
        FunctionalLocationDTO functionalLocationDTO2 = new FunctionalLocationDTO();
        assertThat(functionalLocationDTO1).isNotEqualTo(functionalLocationDTO2);
        functionalLocationDTO2.setId(functionalLocationDTO1.getId());
        assertThat(functionalLocationDTO1).isEqualTo(functionalLocationDTO2);
        functionalLocationDTO2.setId(2L);
        assertThat(functionalLocationDTO1).isNotEqualTo(functionalLocationDTO2);
        functionalLocationDTO1.setId(null);
        assertThat(functionalLocationDTO1).isNotEqualTo(functionalLocationDTO2);
    }
}

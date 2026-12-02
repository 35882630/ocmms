package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ExcavationPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ExcavationPermitDTO.class);
        ExcavationPermitDTO excavationPermitDTO1 = new ExcavationPermitDTO();
        excavationPermitDTO1.setId(1L);
        ExcavationPermitDTO excavationPermitDTO2 = new ExcavationPermitDTO();
        assertThat(excavationPermitDTO1).isNotEqualTo(excavationPermitDTO2);
        excavationPermitDTO2.setId(excavationPermitDTO1.getId());
        assertThat(excavationPermitDTO1).isEqualTo(excavationPermitDTO2);
        excavationPermitDTO2.setId(2L);
        assertThat(excavationPermitDTO1).isNotEqualTo(excavationPermitDTO2);
        excavationPermitDTO1.setId(null);
        assertThat(excavationPermitDTO1).isNotEqualTo(excavationPermitDTO2);
    }
}

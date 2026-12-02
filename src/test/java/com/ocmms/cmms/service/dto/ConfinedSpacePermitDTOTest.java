package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ConfinedSpacePermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ConfinedSpacePermitDTO.class);
        ConfinedSpacePermitDTO confinedSpacePermitDTO1 = new ConfinedSpacePermitDTO();
        confinedSpacePermitDTO1.setId(1L);
        ConfinedSpacePermitDTO confinedSpacePermitDTO2 = new ConfinedSpacePermitDTO();
        assertThat(confinedSpacePermitDTO1).isNotEqualTo(confinedSpacePermitDTO2);
        confinedSpacePermitDTO2.setId(confinedSpacePermitDTO1.getId());
        assertThat(confinedSpacePermitDTO1).isEqualTo(confinedSpacePermitDTO2);
        confinedSpacePermitDTO2.setId(2L);
        assertThat(confinedSpacePermitDTO1).isNotEqualTo(confinedSpacePermitDTO2);
        confinedSpacePermitDTO1.setId(null);
        assertThat(confinedSpacePermitDTO1).isNotEqualTo(confinedSpacePermitDTO2);
    }
}

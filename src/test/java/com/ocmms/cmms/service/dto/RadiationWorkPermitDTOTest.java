package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RadiationWorkPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RadiationWorkPermitDTO.class);
        RadiationWorkPermitDTO radiationWorkPermitDTO1 = new RadiationWorkPermitDTO();
        radiationWorkPermitDTO1.setId(1L);
        RadiationWorkPermitDTO radiationWorkPermitDTO2 = new RadiationWorkPermitDTO();
        assertThat(radiationWorkPermitDTO1).isNotEqualTo(radiationWorkPermitDTO2);
        radiationWorkPermitDTO2.setId(radiationWorkPermitDTO1.getId());
        assertThat(radiationWorkPermitDTO1).isEqualTo(radiationWorkPermitDTO2);
        radiationWorkPermitDTO2.setId(2L);
        assertThat(radiationWorkPermitDTO1).isNotEqualTo(radiationWorkPermitDTO2);
        radiationWorkPermitDTO1.setId(null);
        assertThat(radiationWorkPermitDTO1).isNotEqualTo(radiationWorkPermitDTO2);
    }
}

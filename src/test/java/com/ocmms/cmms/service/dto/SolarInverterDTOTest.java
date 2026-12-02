package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarInverterDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarInverterDTO.class);
        SolarInverterDTO solarInverterDTO1 = new SolarInverterDTO();
        solarInverterDTO1.setId(1L);
        SolarInverterDTO solarInverterDTO2 = new SolarInverterDTO();
        assertThat(solarInverterDTO1).isNotEqualTo(solarInverterDTO2);
        solarInverterDTO2.setId(solarInverterDTO1.getId());
        assertThat(solarInverterDTO1).isEqualTo(solarInverterDTO2);
        solarInverterDTO2.setId(2L);
        assertThat(solarInverterDTO1).isNotEqualTo(solarInverterDTO2);
        solarInverterDTO1.setId(null);
        assertThat(solarInverterDTO1).isNotEqualTo(solarInverterDTO2);
    }
}

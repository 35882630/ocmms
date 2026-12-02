package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarDcArrayDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarDcArrayDTO.class);
        SolarDcArrayDTO solarDcArrayDTO1 = new SolarDcArrayDTO();
        solarDcArrayDTO1.setId(1L);
        SolarDcArrayDTO solarDcArrayDTO2 = new SolarDcArrayDTO();
        assertThat(solarDcArrayDTO1).isNotEqualTo(solarDcArrayDTO2);
        solarDcArrayDTO2.setId(solarDcArrayDTO1.getId());
        assertThat(solarDcArrayDTO1).isEqualTo(solarDcArrayDTO2);
        solarDcArrayDTO2.setId(2L);
        assertThat(solarDcArrayDTO1).isNotEqualTo(solarDcArrayDTO2);
        solarDcArrayDTO1.setId(null);
        assertThat(solarDcArrayDTO1).isNotEqualTo(solarDcArrayDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarPanelModelDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarPanelModelDTO.class);
        SolarPanelModelDTO solarPanelModelDTO1 = new SolarPanelModelDTO();
        solarPanelModelDTO1.setId(1L);
        SolarPanelModelDTO solarPanelModelDTO2 = new SolarPanelModelDTO();
        assertThat(solarPanelModelDTO1).isNotEqualTo(solarPanelModelDTO2);
        solarPanelModelDTO2.setId(solarPanelModelDTO1.getId());
        assertThat(solarPanelModelDTO1).isEqualTo(solarPanelModelDTO2);
        solarPanelModelDTO2.setId(2L);
        assertThat(solarPanelModelDTO1).isNotEqualTo(solarPanelModelDTO2);
        solarPanelModelDTO1.setId(null);
        assertThat(solarPanelModelDTO1).isNotEqualTo(solarPanelModelDTO2);
    }
}

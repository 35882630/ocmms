package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarPowerStationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarPowerStationDTO.class);
        SolarPowerStationDTO solarPowerStationDTO1 = new SolarPowerStationDTO();
        solarPowerStationDTO1.setId(1L);
        SolarPowerStationDTO solarPowerStationDTO2 = new SolarPowerStationDTO();
        assertThat(solarPowerStationDTO1).isNotEqualTo(solarPowerStationDTO2);
        solarPowerStationDTO2.setId(solarPowerStationDTO1.getId());
        assertThat(solarPowerStationDTO1).isEqualTo(solarPowerStationDTO2);
        solarPowerStationDTO2.setId(2L);
        assertThat(solarPowerStationDTO1).isNotEqualTo(solarPowerStationDTO2);
        solarPowerStationDTO1.setId(null);
        assertThat(solarPowerStationDTO1).isNotEqualTo(solarPowerStationDTO2);
    }
}

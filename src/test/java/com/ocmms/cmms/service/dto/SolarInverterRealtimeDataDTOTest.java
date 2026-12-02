package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarInverterRealtimeDataDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarInverterRealtimeDataDTO.class);
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO1 = new SolarInverterRealtimeDataDTO();
        solarInverterRealtimeDataDTO1.setId(1L);
        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO2 = new SolarInverterRealtimeDataDTO();
        assertThat(solarInverterRealtimeDataDTO1).isNotEqualTo(solarInverterRealtimeDataDTO2);
        solarInverterRealtimeDataDTO2.setId(solarInverterRealtimeDataDTO1.getId());
        assertThat(solarInverterRealtimeDataDTO1).isEqualTo(solarInverterRealtimeDataDTO2);
        solarInverterRealtimeDataDTO2.setId(2L);
        assertThat(solarInverterRealtimeDataDTO1).isNotEqualTo(solarInverterRealtimeDataDTO2);
        solarInverterRealtimeDataDTO1.setId(null);
        assertThat(solarInverterRealtimeDataDTO1).isNotEqualTo(solarInverterRealtimeDataDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarDcArrayRealtimeDataDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarDcArrayRealtimeDataDTO.class);
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO1 = new SolarDcArrayRealtimeDataDTO();
        solarDcArrayRealtimeDataDTO1.setId(1L);
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO2 = new SolarDcArrayRealtimeDataDTO();
        assertThat(solarDcArrayRealtimeDataDTO1).isNotEqualTo(solarDcArrayRealtimeDataDTO2);
        solarDcArrayRealtimeDataDTO2.setId(solarDcArrayRealtimeDataDTO1.getId());
        assertThat(solarDcArrayRealtimeDataDTO1).isEqualTo(solarDcArrayRealtimeDataDTO2);
        solarDcArrayRealtimeDataDTO2.setId(2L);
        assertThat(solarDcArrayRealtimeDataDTO1).isNotEqualTo(solarDcArrayRealtimeDataDTO2);
        solarDcArrayRealtimeDataDTO1.setId(null);
        assertThat(solarDcArrayRealtimeDataDTO1).isNotEqualTo(solarDcArrayRealtimeDataDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarGenerationHistoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarGenerationHistoryDTO.class);
        SolarGenerationHistoryDTO solarGenerationHistoryDTO1 = new SolarGenerationHistoryDTO();
        solarGenerationHistoryDTO1.setId(1L);
        SolarGenerationHistoryDTO solarGenerationHistoryDTO2 = new SolarGenerationHistoryDTO();
        assertThat(solarGenerationHistoryDTO1).isNotEqualTo(solarGenerationHistoryDTO2);
        solarGenerationHistoryDTO2.setId(solarGenerationHistoryDTO1.getId());
        assertThat(solarGenerationHistoryDTO1).isEqualTo(solarGenerationHistoryDTO2);
        solarGenerationHistoryDTO2.setId(2L);
        assertThat(solarGenerationHistoryDTO1).isNotEqualTo(solarGenerationHistoryDTO2);
        solarGenerationHistoryDTO1.setId(null);
        assertThat(solarGenerationHistoryDTO1).isNotEqualTo(solarGenerationHistoryDTO2);
    }
}

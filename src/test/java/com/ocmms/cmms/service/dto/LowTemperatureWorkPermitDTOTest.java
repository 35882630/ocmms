package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LowTemperatureWorkPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LowTemperatureWorkPermitDTO.class);
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO1 = new LowTemperatureWorkPermitDTO();
        lowTemperatureWorkPermitDTO1.setId(1L);
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO2 = new LowTemperatureWorkPermitDTO();
        assertThat(lowTemperatureWorkPermitDTO1).isNotEqualTo(lowTemperatureWorkPermitDTO2);
        lowTemperatureWorkPermitDTO2.setId(lowTemperatureWorkPermitDTO1.getId());
        assertThat(lowTemperatureWorkPermitDTO1).isEqualTo(lowTemperatureWorkPermitDTO2);
        lowTemperatureWorkPermitDTO2.setId(2L);
        assertThat(lowTemperatureWorkPermitDTO1).isNotEqualTo(lowTemperatureWorkPermitDTO2);
        lowTemperatureWorkPermitDTO1.setId(null);
        assertThat(lowTemperatureWorkPermitDTO1).isNotEqualTo(lowTemperatureWorkPermitDTO2);
    }
}

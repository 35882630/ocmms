package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EhssRateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EhssRateDTO.class);
        EhssRateDTO ehssRateDTO1 = new EhssRateDTO();
        ehssRateDTO1.setId(1L);
        EhssRateDTO ehssRateDTO2 = new EhssRateDTO();
        assertThat(ehssRateDTO1).isNotEqualTo(ehssRateDTO2);
        ehssRateDTO2.setId(ehssRateDTO1.getId());
        assertThat(ehssRateDTO1).isEqualTo(ehssRateDTO2);
        ehssRateDTO2.setId(2L);
        assertThat(ehssRateDTO1).isNotEqualTo(ehssRateDTO2);
        ehssRateDTO1.setId(null);
        assertThat(ehssRateDTO1).isNotEqualTo(ehssRateDTO2);
    }
}

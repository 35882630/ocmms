package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoHazardousPointDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoHazardousPointDTO.class);
        LotoHazardousPointDTO lotoHazardousPointDTO1 = new LotoHazardousPointDTO();
        lotoHazardousPointDTO1.setId(1L);
        LotoHazardousPointDTO lotoHazardousPointDTO2 = new LotoHazardousPointDTO();
        assertThat(lotoHazardousPointDTO1).isNotEqualTo(lotoHazardousPointDTO2);
        lotoHazardousPointDTO2.setId(lotoHazardousPointDTO1.getId());
        assertThat(lotoHazardousPointDTO1).isEqualTo(lotoHazardousPointDTO2);
        lotoHazardousPointDTO2.setId(2L);
        assertThat(lotoHazardousPointDTO1).isNotEqualTo(lotoHazardousPointDTO2);
        lotoHazardousPointDTO1.setId(null);
        assertThat(lotoHazardousPointDTO1).isNotEqualTo(lotoHazardousPointDTO2);
    }
}

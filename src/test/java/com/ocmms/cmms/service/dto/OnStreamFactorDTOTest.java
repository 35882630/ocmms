package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OnStreamFactorDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OnStreamFactorDTO.class);
        OnStreamFactorDTO onStreamFactorDTO1 = new OnStreamFactorDTO();
        onStreamFactorDTO1.setId(1L);
        OnStreamFactorDTO onStreamFactorDTO2 = new OnStreamFactorDTO();
        assertThat(onStreamFactorDTO1).isNotEqualTo(onStreamFactorDTO2);
        onStreamFactorDTO2.setId(onStreamFactorDTO1.getId());
        assertThat(onStreamFactorDTO1).isEqualTo(onStreamFactorDTO2);
        onStreamFactorDTO2.setId(2L);
        assertThat(onStreamFactorDTO1).isNotEqualTo(onStreamFactorDTO2);
        onStreamFactorDTO1.setId(null);
        assertThat(onStreamFactorDTO1).isNotEqualTo(onStreamFactorDTO2);
    }
}

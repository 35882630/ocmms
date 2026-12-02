package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HotWorkPermitDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(HotWorkPermitDTO.class);
        HotWorkPermitDTO hotWorkPermitDTO1 = new HotWorkPermitDTO();
        hotWorkPermitDTO1.setId(1L);
        HotWorkPermitDTO hotWorkPermitDTO2 = new HotWorkPermitDTO();
        assertThat(hotWorkPermitDTO1).isNotEqualTo(hotWorkPermitDTO2);
        hotWorkPermitDTO2.setId(hotWorkPermitDTO1.getId());
        assertThat(hotWorkPermitDTO1).isEqualTo(hotWorkPermitDTO2);
        hotWorkPermitDTO2.setId(2L);
        assertThat(hotWorkPermitDTO1).isNotEqualTo(hotWorkPermitDTO2);
        hotWorkPermitDTO1.setId(null);
        assertThat(hotWorkPermitDTO1).isNotEqualTo(hotWorkPermitDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoPotentialHazardousDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoPotentialHazardousDTO.class);
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO1 = new LotoPotentialHazardousDTO();
        lotoPotentialHazardousDTO1.setId(1L);
        LotoPotentialHazardousDTO lotoPotentialHazardousDTO2 = new LotoPotentialHazardousDTO();
        assertThat(lotoPotentialHazardousDTO1).isNotEqualTo(lotoPotentialHazardousDTO2);
        lotoPotentialHazardousDTO2.setId(lotoPotentialHazardousDTO1.getId());
        assertThat(lotoPotentialHazardousDTO1).isEqualTo(lotoPotentialHazardousDTO2);
        lotoPotentialHazardousDTO2.setId(2L);
        assertThat(lotoPotentialHazardousDTO1).isNotEqualTo(lotoPotentialHazardousDTO2);
        lotoPotentialHazardousDTO1.setId(null);
        assertThat(lotoPotentialHazardousDTO1).isNotEqualTo(lotoPotentialHazardousDTO2);
    }
}

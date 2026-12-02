package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class QualityRateDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(QualityRateDTO.class);
        QualityRateDTO qualityRateDTO1 = new QualityRateDTO();
        qualityRateDTO1.setId(1L);
        QualityRateDTO qualityRateDTO2 = new QualityRateDTO();
        assertThat(qualityRateDTO1).isNotEqualTo(qualityRateDTO2);
        qualityRateDTO2.setId(qualityRateDTO1.getId());
        assertThat(qualityRateDTO1).isEqualTo(qualityRateDTO2);
        qualityRateDTO2.setId(2L);
        assertThat(qualityRateDTO1).isNotEqualTo(qualityRateDTO2);
        qualityRateDTO1.setId(null);
        assertThat(qualityRateDTO1).isNotEqualTo(qualityRateDTO2);
    }
}

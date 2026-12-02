package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OtDataSourceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OtDataSourceDTO.class);
        OtDataSourceDTO otDataSourceDTO1 = new OtDataSourceDTO();
        otDataSourceDTO1.setId(1L);
        OtDataSourceDTO otDataSourceDTO2 = new OtDataSourceDTO();
        assertThat(otDataSourceDTO1).isNotEqualTo(otDataSourceDTO2);
        otDataSourceDTO2.setId(otDataSourceDTO1.getId());
        assertThat(otDataSourceDTO1).isEqualTo(otDataSourceDTO2);
        otDataSourceDTO2.setId(2L);
        assertThat(otDataSourceDTO1).isNotEqualTo(otDataSourceDTO2);
        otDataSourceDTO1.setId(null);
        assertThat(otDataSourceDTO1).isNotEqualTo(otDataSourceDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OtTagConfigurationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OtTagConfigurationDTO.class);
        OtTagConfigurationDTO otTagConfigurationDTO1 = new OtTagConfigurationDTO();
        otTagConfigurationDTO1.setId(1L);
        OtTagConfigurationDTO otTagConfigurationDTO2 = new OtTagConfigurationDTO();
        assertThat(otTagConfigurationDTO1).isNotEqualTo(otTagConfigurationDTO2);
        otTagConfigurationDTO2.setId(otTagConfigurationDTO1.getId());
        assertThat(otTagConfigurationDTO1).isEqualTo(otTagConfigurationDTO2);
        otTagConfigurationDTO2.setId(2L);
        assertThat(otTagConfigurationDTO1).isNotEqualTo(otTagConfigurationDTO2);
        otTagConfigurationDTO1.setId(null);
        assertThat(otTagConfigurationDTO1).isNotEqualTo(otTagConfigurationDTO2);
    }
}

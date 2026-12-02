package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArtemisConfigurationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ArtemisConfigurationDTO.class);
        ArtemisConfigurationDTO artemisConfigurationDTO1 = new ArtemisConfigurationDTO();
        artemisConfigurationDTO1.setId(1L);
        ArtemisConfigurationDTO artemisConfigurationDTO2 = new ArtemisConfigurationDTO();
        assertThat(artemisConfigurationDTO1).isNotEqualTo(artemisConfigurationDTO2);
        artemisConfigurationDTO2.setId(artemisConfigurationDTO1.getId());
        assertThat(artemisConfigurationDTO1).isEqualTo(artemisConfigurationDTO2);
        artemisConfigurationDTO2.setId(2L);
        assertThat(artemisConfigurationDTO1).isNotEqualTo(artemisConfigurationDTO2);
        artemisConfigurationDTO1.setId(null);
        assertThat(artemisConfigurationDTO1).isNotEqualTo(artemisConfigurationDTO2);
    }
}

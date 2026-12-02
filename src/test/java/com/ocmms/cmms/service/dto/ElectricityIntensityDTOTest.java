package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ElectricityIntensityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ElectricityIntensityDTO.class);
        ElectricityIntensityDTO electricityIntensityDTO1 = new ElectricityIntensityDTO();
        electricityIntensityDTO1.setId(1L);
        ElectricityIntensityDTO electricityIntensityDTO2 = new ElectricityIntensityDTO();
        assertThat(electricityIntensityDTO1).isNotEqualTo(electricityIntensityDTO2);
        electricityIntensityDTO2.setId(electricityIntensityDTO1.getId());
        assertThat(electricityIntensityDTO1).isEqualTo(electricityIntensityDTO2);
        electricityIntensityDTO2.setId(2L);
        assertThat(electricityIntensityDTO1).isNotEqualTo(electricityIntensityDTO2);
        electricityIntensityDTO1.setId(null);
        assertThat(electricityIntensityDTO1).isNotEqualTo(electricityIntensityDTO2);
    }
}

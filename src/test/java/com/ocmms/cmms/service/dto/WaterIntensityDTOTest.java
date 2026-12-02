package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WaterIntensityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WaterIntensityDTO.class);
        WaterIntensityDTO waterIntensityDTO1 = new WaterIntensityDTO();
        waterIntensityDTO1.setId(1L);
        WaterIntensityDTO waterIntensityDTO2 = new WaterIntensityDTO();
        assertThat(waterIntensityDTO1).isNotEqualTo(waterIntensityDTO2);
        waterIntensityDTO2.setId(waterIntensityDTO1.getId());
        assertThat(waterIntensityDTO1).isEqualTo(waterIntensityDTO2);
        waterIntensityDTO2.setId(2L);
        assertThat(waterIntensityDTO1).isNotEqualTo(waterIntensityDTO2);
        waterIntensityDTO1.setId(null);
        assertThat(waterIntensityDTO1).isNotEqualTo(waterIntensityDTO2);
    }
}

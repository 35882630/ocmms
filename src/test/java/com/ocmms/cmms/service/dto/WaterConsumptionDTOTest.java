package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WaterConsumptionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WaterConsumptionDTO.class);
        WaterConsumptionDTO waterConsumptionDTO1 = new WaterConsumptionDTO();
        waterConsumptionDTO1.setId(1L);
        WaterConsumptionDTO waterConsumptionDTO2 = new WaterConsumptionDTO();
        assertThat(waterConsumptionDTO1).isNotEqualTo(waterConsumptionDTO2);
        waterConsumptionDTO2.setId(waterConsumptionDTO1.getId());
        assertThat(waterConsumptionDTO1).isEqualTo(waterConsumptionDTO2);
        waterConsumptionDTO2.setId(2L);
        assertThat(waterConsumptionDTO1).isNotEqualTo(waterConsumptionDTO2);
        waterConsumptionDTO1.setId(null);
        assertThat(waterConsumptionDTO1).isNotEqualTo(waterConsumptionDTO2);
    }
}

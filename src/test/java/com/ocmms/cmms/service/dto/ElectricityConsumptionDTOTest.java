package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ElectricityConsumptionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ElectricityConsumptionDTO.class);
        ElectricityConsumptionDTO electricityConsumptionDTO1 = new ElectricityConsumptionDTO();
        electricityConsumptionDTO1.setId(1L);
        ElectricityConsumptionDTO electricityConsumptionDTO2 = new ElectricityConsumptionDTO();
        assertThat(electricityConsumptionDTO1).isNotEqualTo(electricityConsumptionDTO2);
        electricityConsumptionDTO2.setId(electricityConsumptionDTO1.getId());
        assertThat(electricityConsumptionDTO1).isEqualTo(electricityConsumptionDTO2);
        electricityConsumptionDTO2.setId(2L);
        assertThat(electricityConsumptionDTO1).isNotEqualTo(electricityConsumptionDTO2);
        electricityConsumptionDTO1.setId(null);
        assertThat(electricityConsumptionDTO1).isNotEqualTo(electricityConsumptionDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductionShiftScheduleDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductionShiftScheduleDTO.class);
        ProductionShiftScheduleDTO productionShiftScheduleDTO1 = new ProductionShiftScheduleDTO();
        productionShiftScheduleDTO1.setId(1L);
        ProductionShiftScheduleDTO productionShiftScheduleDTO2 = new ProductionShiftScheduleDTO();
        assertThat(productionShiftScheduleDTO1).isNotEqualTo(productionShiftScheduleDTO2);
        productionShiftScheduleDTO2.setId(productionShiftScheduleDTO1.getId());
        assertThat(productionShiftScheduleDTO1).isEqualTo(productionShiftScheduleDTO2);
        productionShiftScheduleDTO2.setId(2L);
        assertThat(productionShiftScheduleDTO1).isNotEqualTo(productionShiftScheduleDTO2);
        productionShiftScheduleDTO1.setId(null);
        assertThat(productionShiftScheduleDTO1).isNotEqualTo(productionShiftScheduleDTO2);
    }
}

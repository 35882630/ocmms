package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OutputPerManHourDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OutputPerManHourDTO.class);
        OutputPerManHourDTO outputPerManHourDTO1 = new OutputPerManHourDTO();
        outputPerManHourDTO1.setId(1L);
        OutputPerManHourDTO outputPerManHourDTO2 = new OutputPerManHourDTO();
        assertThat(outputPerManHourDTO1).isNotEqualTo(outputPerManHourDTO2);
        outputPerManHourDTO2.setId(outputPerManHourDTO1.getId());
        assertThat(outputPerManHourDTO1).isEqualTo(outputPerManHourDTO2);
        outputPerManHourDTO2.setId(2L);
        assertThat(outputPerManHourDTO1).isNotEqualTo(outputPerManHourDTO2);
        outputPerManHourDTO1.setId(null);
        assertThat(outputPerManHourDTO1).isNotEqualTo(outputPerManHourDTO2);
    }
}

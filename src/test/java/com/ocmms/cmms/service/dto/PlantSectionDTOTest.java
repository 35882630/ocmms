package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PlantSectionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PlantSectionDTO.class);
        PlantSectionDTO plantSectionDTO1 = new PlantSectionDTO();
        plantSectionDTO1.setId(1L);
        PlantSectionDTO plantSectionDTO2 = new PlantSectionDTO();
        assertThat(plantSectionDTO1).isNotEqualTo(plantSectionDTO2);
        plantSectionDTO2.setId(plantSectionDTO1.getId());
        assertThat(plantSectionDTO1).isEqualTo(plantSectionDTO2);
        plantSectionDTO2.setId(2L);
        assertThat(plantSectionDTO1).isNotEqualTo(plantSectionDTO2);
        plantSectionDTO1.setId(null);
        assertThat(plantSectionDTO1).isNotEqualTo(plantSectionDTO2);
    }
}

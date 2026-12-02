package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SpecialEquipmentDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SpecialEquipmentDTO.class);
        SpecialEquipmentDTO specialEquipmentDTO1 = new SpecialEquipmentDTO();
        specialEquipmentDTO1.setId(1L);
        SpecialEquipmentDTO specialEquipmentDTO2 = new SpecialEquipmentDTO();
        assertThat(specialEquipmentDTO1).isNotEqualTo(specialEquipmentDTO2);
        specialEquipmentDTO2.setId(specialEquipmentDTO1.getId());
        assertThat(specialEquipmentDTO1).isEqualTo(specialEquipmentDTO2);
        specialEquipmentDTO2.setId(2L);
        assertThat(specialEquipmentDTO1).isNotEqualTo(specialEquipmentDTO2);
        specialEquipmentDTO1.setId(null);
        assertThat(specialEquipmentDTO1).isNotEqualTo(specialEquipmentDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EquipmentTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EquipmentTypeDTO.class);
        EquipmentTypeDTO equipmentTypeDTO1 = new EquipmentTypeDTO();
        equipmentTypeDTO1.setId(1L);
        EquipmentTypeDTO equipmentTypeDTO2 = new EquipmentTypeDTO();
        assertThat(equipmentTypeDTO1).isNotEqualTo(equipmentTypeDTO2);
        equipmentTypeDTO2.setId(equipmentTypeDTO1.getId());
        assertThat(equipmentTypeDTO1).isEqualTo(equipmentTypeDTO2);
        equipmentTypeDTO2.setId(2L);
        assertThat(equipmentTypeDTO1).isNotEqualTo(equipmentTypeDTO2);
        equipmentTypeDTO1.setId(null);
        assertThat(equipmentTypeDTO1).isNotEqualTo(equipmentTypeDTO2);
    }
}

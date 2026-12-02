package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EquipmentStatusDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EquipmentStatusDTO.class);
        EquipmentStatusDTO equipmentStatusDTO1 = new EquipmentStatusDTO();
        equipmentStatusDTO1.setId(1L);
        EquipmentStatusDTO equipmentStatusDTO2 = new EquipmentStatusDTO();
        assertThat(equipmentStatusDTO1).isNotEqualTo(equipmentStatusDTO2);
        equipmentStatusDTO2.setId(equipmentStatusDTO1.getId());
        assertThat(equipmentStatusDTO1).isEqualTo(equipmentStatusDTO2);
        equipmentStatusDTO2.setId(2L);
        assertThat(equipmentStatusDTO1).isNotEqualTo(equipmentStatusDTO2);
        equipmentStatusDTO1.setId(null);
        assertThat(equipmentStatusDTO1).isNotEqualTo(equipmentStatusDTO2);
    }
}

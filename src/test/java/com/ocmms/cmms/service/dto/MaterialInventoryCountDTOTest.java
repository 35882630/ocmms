package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInventoryCountDTO.class);
        MaterialInventoryCountDTO materialInventoryCountDTO1 = new MaterialInventoryCountDTO();
        materialInventoryCountDTO1.setId(1L);
        MaterialInventoryCountDTO materialInventoryCountDTO2 = new MaterialInventoryCountDTO();
        assertThat(materialInventoryCountDTO1).isNotEqualTo(materialInventoryCountDTO2);
        materialInventoryCountDTO2.setId(materialInventoryCountDTO1.getId());
        assertThat(materialInventoryCountDTO1).isEqualTo(materialInventoryCountDTO2);
        materialInventoryCountDTO2.setId(2L);
        assertThat(materialInventoryCountDTO1).isNotEqualTo(materialInventoryCountDTO2);
        materialInventoryCountDTO1.setId(null);
        assertThat(materialInventoryCountDTO1).isNotEqualTo(materialInventoryCountDTO2);
    }
}

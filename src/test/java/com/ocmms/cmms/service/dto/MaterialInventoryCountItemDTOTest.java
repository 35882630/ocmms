package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountItemDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInventoryCountItemDTO.class);
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO1 = new MaterialInventoryCountItemDTO();
        materialInventoryCountItemDTO1.setId(1L);
        MaterialInventoryCountItemDTO materialInventoryCountItemDTO2 = new MaterialInventoryCountItemDTO();
        assertThat(materialInventoryCountItemDTO1).isNotEqualTo(materialInventoryCountItemDTO2);
        materialInventoryCountItemDTO2.setId(materialInventoryCountItemDTO1.getId());
        assertThat(materialInventoryCountItemDTO1).isEqualTo(materialInventoryCountItemDTO2);
        materialInventoryCountItemDTO2.setId(2L);
        assertThat(materialInventoryCountItemDTO1).isNotEqualTo(materialInventoryCountItemDTO2);
        materialInventoryCountItemDTO1.setId(null);
        assertThat(materialInventoryCountItemDTO1).isNotEqualTo(materialInventoryCountItemDTO2);
    }
}

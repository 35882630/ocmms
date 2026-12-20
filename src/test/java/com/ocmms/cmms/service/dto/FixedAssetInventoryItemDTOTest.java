package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryItemDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FixedAssetInventoryItemDTO.class);
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO1 = new FixedAssetInventoryItemDTO();
        fixedAssetInventoryItemDTO1.setId(1L);
        FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO2 = new FixedAssetInventoryItemDTO();
        assertThat(fixedAssetInventoryItemDTO1).isNotEqualTo(fixedAssetInventoryItemDTO2);
        fixedAssetInventoryItemDTO2.setId(fixedAssetInventoryItemDTO1.getId());
        assertThat(fixedAssetInventoryItemDTO1).isEqualTo(fixedAssetInventoryItemDTO2);
        fixedAssetInventoryItemDTO2.setId(2L);
        assertThat(fixedAssetInventoryItemDTO1).isNotEqualTo(fixedAssetInventoryItemDTO2);
        fixedAssetInventoryItemDTO1.setId(null);
        assertThat(fixedAssetInventoryItemDTO1).isNotEqualTo(fixedAssetInventoryItemDTO2);
    }
}

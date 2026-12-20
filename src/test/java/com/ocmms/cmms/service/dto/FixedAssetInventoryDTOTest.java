package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FixedAssetInventoryDTO.class);
        FixedAssetInventoryDTO fixedAssetInventoryDTO1 = new FixedAssetInventoryDTO();
        fixedAssetInventoryDTO1.setId(1L);
        FixedAssetInventoryDTO fixedAssetInventoryDTO2 = new FixedAssetInventoryDTO();
        assertThat(fixedAssetInventoryDTO1).isNotEqualTo(fixedAssetInventoryDTO2);
        fixedAssetInventoryDTO2.setId(fixedAssetInventoryDTO1.getId());
        assertThat(fixedAssetInventoryDTO1).isEqualTo(fixedAssetInventoryDTO2);
        fixedAssetInventoryDTO2.setId(2L);
        assertThat(fixedAssetInventoryDTO1).isNotEqualTo(fixedAssetInventoryDTO2);
        fixedAssetInventoryDTO1.setId(null);
        assertThat(fixedAssetInventoryDTO1).isNotEqualTo(fixedAssetInventoryDTO2);
    }
}

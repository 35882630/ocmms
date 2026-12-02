package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FixedAssetDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FixedAssetDTO.class);
        FixedAssetDTO fixedAssetDTO1 = new FixedAssetDTO();
        fixedAssetDTO1.setId(1L);
        FixedAssetDTO fixedAssetDTO2 = new FixedAssetDTO();
        assertThat(fixedAssetDTO1).isNotEqualTo(fixedAssetDTO2);
        fixedAssetDTO2.setId(fixedAssetDTO1.getId());
        assertThat(fixedAssetDTO1).isEqualTo(fixedAssetDTO2);
        fixedAssetDTO2.setId(2L);
        assertThat(fixedAssetDTO1).isNotEqualTo(fixedAssetDTO2);
        fixedAssetDTO1.setId(null);
        assertThat(fixedAssetDTO1).isNotEqualTo(fixedAssetDTO2);
    }
}

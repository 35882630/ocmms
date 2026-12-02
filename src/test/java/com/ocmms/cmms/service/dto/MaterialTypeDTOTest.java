package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialTypeDTO.class);
        MaterialTypeDTO materialTypeDTO1 = new MaterialTypeDTO();
        materialTypeDTO1.setId(1L);
        MaterialTypeDTO materialTypeDTO2 = new MaterialTypeDTO();
        assertThat(materialTypeDTO1).isNotEqualTo(materialTypeDTO2);
        materialTypeDTO2.setId(materialTypeDTO1.getId());
        assertThat(materialTypeDTO1).isEqualTo(materialTypeDTO2);
        materialTypeDTO2.setId(2L);
        assertThat(materialTypeDTO1).isNotEqualTo(materialTypeDTO2);
        materialTypeDTO1.setId(null);
        assertThat(materialTypeDTO1).isNotEqualTo(materialTypeDTO2);
    }
}

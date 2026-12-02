package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialCategoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialCategoryDTO.class);
        MaterialCategoryDTO materialCategoryDTO1 = new MaterialCategoryDTO();
        materialCategoryDTO1.setId(1L);
        MaterialCategoryDTO materialCategoryDTO2 = new MaterialCategoryDTO();
        assertThat(materialCategoryDTO1).isNotEqualTo(materialCategoryDTO2);
        materialCategoryDTO2.setId(materialCategoryDTO1.getId());
        assertThat(materialCategoryDTO1).isEqualTo(materialCategoryDTO2);
        materialCategoryDTO2.setId(2L);
        assertThat(materialCategoryDTO1).isNotEqualTo(materialCategoryDTO2);
        materialCategoryDTO1.setId(null);
        assertThat(materialCategoryDTO1).isNotEqualTo(materialCategoryDTO2);
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialCategoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialCategoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialCategory.class);
        MaterialCategory materialCategory1 = getMaterialCategorySample1();
        MaterialCategory materialCategory2 = new MaterialCategory();
        assertThat(materialCategory1).isNotEqualTo(materialCategory2);

        materialCategory2.setId(materialCategory1.getId());
        assertThat(materialCategory1).isEqualTo(materialCategory2);

        materialCategory2 = getMaterialCategorySample2();
        assertThat(materialCategory1).isNotEqualTo(materialCategory2);
    }
}

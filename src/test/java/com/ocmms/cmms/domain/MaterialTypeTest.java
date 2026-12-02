package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialType.class);
        MaterialType materialType1 = getMaterialTypeSample1();
        MaterialType materialType2 = new MaterialType();
        assertThat(materialType1).isNotEqualTo(materialType2);

        materialType2.setId(materialType1.getId());
        assertThat(materialType1).isEqualTo(materialType2);

        materialType2 = getMaterialTypeSample2();
        assertThat(materialType1).isNotEqualTo(materialType2);
    }
}

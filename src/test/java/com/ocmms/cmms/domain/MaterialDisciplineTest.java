package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialDisciplineTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialDisciplineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialDiscipline.class);
        MaterialDiscipline materialDiscipline1 = getMaterialDisciplineSample1();
        MaterialDiscipline materialDiscipline2 = new MaterialDiscipline();
        assertThat(materialDiscipline1).isNotEqualTo(materialDiscipline2);

        materialDiscipline2.setId(materialDiscipline1.getId());
        assertThat(materialDiscipline1).isEqualTo(materialDiscipline2);

        materialDiscipline2 = getMaterialDisciplineSample2();
        assertThat(materialDiscipline1).isNotEqualTo(materialDiscipline2);
    }
}

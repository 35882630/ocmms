package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialDisciplineDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialDisciplineDTO.class);
        MaterialDisciplineDTO materialDisciplineDTO1 = new MaterialDisciplineDTO();
        materialDisciplineDTO1.setId(1L);
        MaterialDisciplineDTO materialDisciplineDTO2 = new MaterialDisciplineDTO();
        assertThat(materialDisciplineDTO1).isNotEqualTo(materialDisciplineDTO2);
        materialDisciplineDTO2.setId(materialDisciplineDTO1.getId());
        assertThat(materialDisciplineDTO1).isEqualTo(materialDisciplineDTO2);
        materialDisciplineDTO2.setId(2L);
        assertThat(materialDisciplineDTO1).isNotEqualTo(materialDisciplineDTO2);
        materialDisciplineDTO1.setId(null);
        assertThat(materialDisciplineDTO1).isNotEqualTo(materialDisciplineDTO2);
    }
}

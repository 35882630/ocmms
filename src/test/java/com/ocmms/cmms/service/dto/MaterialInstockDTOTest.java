package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInstockDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInstockDTO.class);
        MaterialInstockDTO materialInstockDTO1 = new MaterialInstockDTO();
        materialInstockDTO1.setId(1L);
        MaterialInstockDTO materialInstockDTO2 = new MaterialInstockDTO();
        assertThat(materialInstockDTO1).isNotEqualTo(materialInstockDTO2);
        materialInstockDTO2.setId(materialInstockDTO1.getId());
        assertThat(materialInstockDTO1).isEqualTo(materialInstockDTO2);
        materialInstockDTO2.setId(2L);
        assertThat(materialInstockDTO1).isNotEqualTo(materialInstockDTO2);
        materialInstockDTO1.setId(null);
        assertThat(materialInstockDTO1).isNotEqualTo(materialInstockDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialOutstockDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialOutstockDTO.class);
        MaterialOutstockDTO materialOutstockDTO1 = new MaterialOutstockDTO();
        materialOutstockDTO1.setId(1L);
        MaterialOutstockDTO materialOutstockDTO2 = new MaterialOutstockDTO();
        assertThat(materialOutstockDTO1).isNotEqualTo(materialOutstockDTO2);
        materialOutstockDTO2.setId(materialOutstockDTO1.getId());
        assertThat(materialOutstockDTO1).isEqualTo(materialOutstockDTO2);
        materialOutstockDTO2.setId(2L);
        assertThat(materialOutstockDTO1).isNotEqualTo(materialOutstockDTO2);
        materialOutstockDTO1.setId(null);
        assertThat(materialOutstockDTO1).isNotEqualTo(materialOutstockDTO2);
    }
}

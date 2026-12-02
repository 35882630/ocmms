package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RegulatoryTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RegulatoryTypeDTO.class);
        RegulatoryTypeDTO regulatoryTypeDTO1 = new RegulatoryTypeDTO();
        regulatoryTypeDTO1.setId(1L);
        RegulatoryTypeDTO regulatoryTypeDTO2 = new RegulatoryTypeDTO();
        assertThat(regulatoryTypeDTO1).isNotEqualTo(regulatoryTypeDTO2);
        regulatoryTypeDTO2.setId(regulatoryTypeDTO1.getId());
        assertThat(regulatoryTypeDTO1).isEqualTo(regulatoryTypeDTO2);
        regulatoryTypeDTO2.setId(2L);
        assertThat(regulatoryTypeDTO1).isNotEqualTo(regulatoryTypeDTO2);
        regulatoryTypeDTO1.setId(null);
        assertThat(regulatoryTypeDTO1).isNotEqualTo(regulatoryTypeDTO2);
    }
}

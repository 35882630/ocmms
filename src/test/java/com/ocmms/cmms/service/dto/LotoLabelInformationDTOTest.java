package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoLabelInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoLabelInformationDTO.class);
        LotoLabelInformationDTO lotoLabelInformationDTO1 = new LotoLabelInformationDTO();
        lotoLabelInformationDTO1.setId(1L);
        LotoLabelInformationDTO lotoLabelInformationDTO2 = new LotoLabelInformationDTO();
        assertThat(lotoLabelInformationDTO1).isNotEqualTo(lotoLabelInformationDTO2);
        lotoLabelInformationDTO2.setId(lotoLabelInformationDTO1.getId());
        assertThat(lotoLabelInformationDTO1).isEqualTo(lotoLabelInformationDTO2);
        lotoLabelInformationDTO2.setId(2L);
        assertThat(lotoLabelInformationDTO1).isNotEqualTo(lotoLabelInformationDTO2);
        lotoLabelInformationDTO1.setId(null);
        assertThat(lotoLabelInformationDTO1).isNotEqualTo(lotoLabelInformationDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoGeneralInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoGeneralInformationDTO.class);
        LotoGeneralInformationDTO lotoGeneralInformationDTO1 = new LotoGeneralInformationDTO();
        lotoGeneralInformationDTO1.setId(1L);
        LotoGeneralInformationDTO lotoGeneralInformationDTO2 = new LotoGeneralInformationDTO();
        assertThat(lotoGeneralInformationDTO1).isNotEqualTo(lotoGeneralInformationDTO2);
        lotoGeneralInformationDTO2.setId(lotoGeneralInformationDTO1.getId());
        assertThat(lotoGeneralInformationDTO1).isEqualTo(lotoGeneralInformationDTO2);
        lotoGeneralInformationDTO2.setId(2L);
        assertThat(lotoGeneralInformationDTO1).isNotEqualTo(lotoGeneralInformationDTO2);
        lotoGeneralInformationDTO1.setId(null);
        assertThat(lotoGeneralInformationDTO1).isNotEqualTo(lotoGeneralInformationDTO2);
    }
}

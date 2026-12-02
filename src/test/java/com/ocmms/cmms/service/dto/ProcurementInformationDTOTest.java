package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcurementInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcurementInformationDTO.class);
        ProcurementInformationDTO procurementInformationDTO1 = new ProcurementInformationDTO();
        procurementInformationDTO1.setId(1L);
        ProcurementInformationDTO procurementInformationDTO2 = new ProcurementInformationDTO();
        assertThat(procurementInformationDTO1).isNotEqualTo(procurementInformationDTO2);
        procurementInformationDTO2.setId(procurementInformationDTO1.getId());
        assertThat(procurementInformationDTO1).isEqualTo(procurementInformationDTO2);
        procurementInformationDTO2.setId(2L);
        assertThat(procurementInformationDTO1).isNotEqualTo(procurementInformationDTO2);
        procurementInformationDTO1.setId(null);
        assertThat(procurementInformationDTO1).isNotEqualTo(procurementInformationDTO2);
    }
}

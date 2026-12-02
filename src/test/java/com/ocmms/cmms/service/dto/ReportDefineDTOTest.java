package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReportDefineDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReportDefineDTO.class);
        ReportDefineDTO reportDefineDTO1 = new ReportDefineDTO();
        reportDefineDTO1.setId(1L);
        ReportDefineDTO reportDefineDTO2 = new ReportDefineDTO();
        assertThat(reportDefineDTO1).isNotEqualTo(reportDefineDTO2);
        reportDefineDTO2.setId(reportDefineDTO1.getId());
        assertThat(reportDefineDTO1).isEqualTo(reportDefineDTO2);
        reportDefineDTO2.setId(2L);
        assertThat(reportDefineDTO1).isNotEqualTo(reportDefineDTO2);
        reportDefineDTO1.setId(null);
        assertThat(reportDefineDTO1).isNotEqualTo(reportDefineDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarFaultDiagnosisDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarFaultDiagnosisDTO.class);
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO1 = new SolarFaultDiagnosisDTO();
        solarFaultDiagnosisDTO1.setId(1L);
        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO2 = new SolarFaultDiagnosisDTO();
        assertThat(solarFaultDiagnosisDTO1).isNotEqualTo(solarFaultDiagnosisDTO2);
        solarFaultDiagnosisDTO2.setId(solarFaultDiagnosisDTO1.getId());
        assertThat(solarFaultDiagnosisDTO1).isEqualTo(solarFaultDiagnosisDTO2);
        solarFaultDiagnosisDTO2.setId(2L);
        assertThat(solarFaultDiagnosisDTO1).isNotEqualTo(solarFaultDiagnosisDTO2);
        solarFaultDiagnosisDTO1.setId(null);
        assertThat(solarFaultDiagnosisDTO1).isNotEqualTo(solarFaultDiagnosisDTO2);
    }
}

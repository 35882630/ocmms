package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class IncidentSeverityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(IncidentSeverityDTO.class);
        IncidentSeverityDTO incidentSeverityDTO1 = new IncidentSeverityDTO();
        incidentSeverityDTO1.setId(1L);
        IncidentSeverityDTO incidentSeverityDTO2 = new IncidentSeverityDTO();
        assertThat(incidentSeverityDTO1).isNotEqualTo(incidentSeverityDTO2);
        incidentSeverityDTO2.setId(incidentSeverityDTO1.getId());
        assertThat(incidentSeverityDTO1).isEqualTo(incidentSeverityDTO2);
        incidentSeverityDTO2.setId(2L);
        assertThat(incidentSeverityDTO1).isNotEqualTo(incidentSeverityDTO2);
        incidentSeverityDTO1.setId(null);
        assertThat(incidentSeverityDTO1).isNotEqualTo(incidentSeverityDTO2);
    }
}

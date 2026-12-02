package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class IncidentTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(IncidentTypeDTO.class);
        IncidentTypeDTO incidentTypeDTO1 = new IncidentTypeDTO();
        incidentTypeDTO1.setId(1L);
        IncidentTypeDTO incidentTypeDTO2 = new IncidentTypeDTO();
        assertThat(incidentTypeDTO1).isNotEqualTo(incidentTypeDTO2);
        incidentTypeDTO2.setId(incidentTypeDTO1.getId());
        assertThat(incidentTypeDTO1).isEqualTo(incidentTypeDTO2);
        incidentTypeDTO2.setId(2L);
        assertThat(incidentTypeDTO1).isNotEqualTo(incidentTypeDTO2);
        incidentTypeDTO1.setId(null);
        assertThat(incidentTypeDTO1).isNotEqualTo(incidentTypeDTO2);
    }
}

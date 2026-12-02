package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class IncidentCategoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(IncidentCategoryDTO.class);
        IncidentCategoryDTO incidentCategoryDTO1 = new IncidentCategoryDTO();
        incidentCategoryDTO1.setId(1L);
        IncidentCategoryDTO incidentCategoryDTO2 = new IncidentCategoryDTO();
        assertThat(incidentCategoryDTO1).isNotEqualTo(incidentCategoryDTO2);
        incidentCategoryDTO2.setId(incidentCategoryDTO1.getId());
        assertThat(incidentCategoryDTO1).isEqualTo(incidentCategoryDTO2);
        incidentCategoryDTO2.setId(2L);
        assertThat(incidentCategoryDTO1).isNotEqualTo(incidentCategoryDTO2);
        incidentCategoryDTO1.setId(null);
        assertThat(incidentCategoryDTO1).isNotEqualTo(incidentCategoryDTO2);
    }
}

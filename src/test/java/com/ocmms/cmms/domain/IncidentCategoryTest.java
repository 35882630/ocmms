package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.IncidentCategoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class IncidentCategoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(IncidentCategory.class);
        IncidentCategory incidentCategory1 = getIncidentCategorySample1();
        IncidentCategory incidentCategory2 = new IncidentCategory();
        assertThat(incidentCategory1).isNotEqualTo(incidentCategory2);

        incidentCategory2.setId(incidentCategory1.getId());
        assertThat(incidentCategory1).isEqualTo(incidentCategory2);

        incidentCategory2 = getIncidentCategorySample2();
        assertThat(incidentCategory1).isNotEqualTo(incidentCategory2);
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.IncidentTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class IncidentTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(IncidentType.class);
        IncidentType incidentType1 = getIncidentTypeSample1();
        IncidentType incidentType2 = new IncidentType();
        assertThat(incidentType1).isNotEqualTo(incidentType2);

        incidentType2.setId(incidentType1.getId());
        assertThat(incidentType1).isEqualTo(incidentType2);

        incidentType2 = getIncidentTypeSample2();
        assertThat(incidentType1).isNotEqualTo(incidentType2);
    }
}

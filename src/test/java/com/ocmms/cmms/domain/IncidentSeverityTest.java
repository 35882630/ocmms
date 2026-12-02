package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.IncidentSeverityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class IncidentSeverityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(IncidentSeverity.class);
        IncidentSeverity incidentSeverity1 = getIncidentSeveritySample1();
        IncidentSeverity incidentSeverity2 = new IncidentSeverity();
        assertThat(incidentSeverity1).isNotEqualTo(incidentSeverity2);

        incidentSeverity2.setId(incidentSeverity1.getId());
        assertThat(incidentSeverity1).isEqualTo(incidentSeverity2);

        incidentSeverity2 = getIncidentSeveritySample2();
        assertThat(incidentSeverity1).isNotEqualTo(incidentSeverity2);
    }
}

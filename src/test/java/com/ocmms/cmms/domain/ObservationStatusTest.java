package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ObservationStatusTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObservationStatusTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObservationStatus.class);
        ObservationStatus observationStatus1 = getObservationStatusSample1();
        ObservationStatus observationStatus2 = new ObservationStatus();
        assertThat(observationStatus1).isNotEqualTo(observationStatus2);

        observationStatus2.setId(observationStatus1.getId());
        assertThat(observationStatus1).isEqualTo(observationStatus2);

        observationStatus2 = getObservationStatusSample2();
        assertThat(observationStatus1).isNotEqualTo(observationStatus2);
    }
}

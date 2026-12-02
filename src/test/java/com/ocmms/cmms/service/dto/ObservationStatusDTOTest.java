package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObservationStatusDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObservationStatusDTO.class);
        ObservationStatusDTO observationStatusDTO1 = new ObservationStatusDTO();
        observationStatusDTO1.setId(1L);
        ObservationStatusDTO observationStatusDTO2 = new ObservationStatusDTO();
        assertThat(observationStatusDTO1).isNotEqualTo(observationStatusDTO2);
        observationStatusDTO2.setId(observationStatusDTO1.getId());
        assertThat(observationStatusDTO1).isEqualTo(observationStatusDTO2);
        observationStatusDTO2.setId(2L);
        assertThat(observationStatusDTO1).isNotEqualTo(observationStatusDTO2);
        observationStatusDTO1.setId(null);
        assertThat(observationStatusDTO1).isNotEqualTo(observationStatusDTO2);
    }
}

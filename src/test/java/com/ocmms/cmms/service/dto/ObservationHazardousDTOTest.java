package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObservationHazardousDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObservationHazardousDTO.class);
        ObservationHazardousDTO observationHazardousDTO1 = new ObservationHazardousDTO();
        observationHazardousDTO1.setId(1L);
        ObservationHazardousDTO observationHazardousDTO2 = new ObservationHazardousDTO();
        assertThat(observationHazardousDTO1).isNotEqualTo(observationHazardousDTO2);
        observationHazardousDTO2.setId(observationHazardousDTO1.getId());
        assertThat(observationHazardousDTO1).isEqualTo(observationHazardousDTO2);
        observationHazardousDTO2.setId(2L);
        assertThat(observationHazardousDTO1).isNotEqualTo(observationHazardousDTO2);
        observationHazardousDTO1.setId(null);
        assertThat(observationHazardousDTO1).isNotEqualTo(observationHazardousDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DoorAccessEventDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DoorAccessEventDTO.class);
        DoorAccessEventDTO doorAccessEventDTO1 = new DoorAccessEventDTO();
        doorAccessEventDTO1.setId(1L);
        DoorAccessEventDTO doorAccessEventDTO2 = new DoorAccessEventDTO();
        assertThat(doorAccessEventDTO1).isNotEqualTo(doorAccessEventDTO2);
        doorAccessEventDTO2.setId(doorAccessEventDTO1.getId());
        assertThat(doorAccessEventDTO1).isEqualTo(doorAccessEventDTO2);
        doorAccessEventDTO2.setId(2L);
        assertThat(doorAccessEventDTO1).isNotEqualTo(doorAccessEventDTO2);
        doorAccessEventDTO1.setId(null);
        assertThat(doorAccessEventDTO1).isNotEqualTo(doorAccessEventDTO2);
    }
}

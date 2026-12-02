package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AlarmPriorityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AlarmPriorityDTO.class);
        AlarmPriorityDTO alarmPriorityDTO1 = new AlarmPriorityDTO();
        alarmPriorityDTO1.setId(1L);
        AlarmPriorityDTO alarmPriorityDTO2 = new AlarmPriorityDTO();
        assertThat(alarmPriorityDTO1).isNotEqualTo(alarmPriorityDTO2);
        alarmPriorityDTO2.setId(alarmPriorityDTO1.getId());
        assertThat(alarmPriorityDTO1).isEqualTo(alarmPriorityDTO2);
        alarmPriorityDTO2.setId(2L);
        assertThat(alarmPriorityDTO1).isNotEqualTo(alarmPriorityDTO2);
        alarmPriorityDTO1.setId(null);
        assertThat(alarmPriorityDTO1).isNotEqualTo(alarmPriorityDTO2);
    }
}

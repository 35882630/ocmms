package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcessAlarmChangeLogDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcessAlarmChangeLogDTO.class);
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO1 = new ProcessAlarmChangeLogDTO();
        processAlarmChangeLogDTO1.setId(1L);
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO2 = new ProcessAlarmChangeLogDTO();
        assertThat(processAlarmChangeLogDTO1).isNotEqualTo(processAlarmChangeLogDTO2);
        processAlarmChangeLogDTO2.setId(processAlarmChangeLogDTO1.getId());
        assertThat(processAlarmChangeLogDTO1).isEqualTo(processAlarmChangeLogDTO2);
        processAlarmChangeLogDTO2.setId(2L);
        assertThat(processAlarmChangeLogDTO1).isNotEqualTo(processAlarmChangeLogDTO2);
        processAlarmChangeLogDTO1.setId(null);
        assertThat(processAlarmChangeLogDTO1).isNotEqualTo(processAlarmChangeLogDTO2);
    }
}

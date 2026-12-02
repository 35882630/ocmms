package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AttendanceRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AttendanceRecordDTO.class);
        AttendanceRecordDTO attendanceRecordDTO1 = new AttendanceRecordDTO();
        attendanceRecordDTO1.setId(1L);
        AttendanceRecordDTO attendanceRecordDTO2 = new AttendanceRecordDTO();
        assertThat(attendanceRecordDTO1).isNotEqualTo(attendanceRecordDTO2);
        attendanceRecordDTO2.setId(attendanceRecordDTO1.getId());
        assertThat(attendanceRecordDTO1).isEqualTo(attendanceRecordDTO2);
        attendanceRecordDTO2.setId(2L);
        assertThat(attendanceRecordDTO1).isNotEqualTo(attendanceRecordDTO2);
        attendanceRecordDTO1.setId(null);
        assertThat(attendanceRecordDTO1).isNotEqualTo(attendanceRecordDTO2);
    }
}

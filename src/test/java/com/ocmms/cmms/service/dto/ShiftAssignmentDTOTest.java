package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ShiftAssignmentDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ShiftAssignmentDTO.class);
        ShiftAssignmentDTO shiftAssignmentDTO1 = new ShiftAssignmentDTO();
        shiftAssignmentDTO1.setId(1L);
        ShiftAssignmentDTO shiftAssignmentDTO2 = new ShiftAssignmentDTO();
        assertThat(shiftAssignmentDTO1).isNotEqualTo(shiftAssignmentDTO2);
        shiftAssignmentDTO2.setId(shiftAssignmentDTO1.getId());
        assertThat(shiftAssignmentDTO1).isEqualTo(shiftAssignmentDTO2);
        shiftAssignmentDTO2.setId(2L);
        assertThat(shiftAssignmentDTO1).isNotEqualTo(shiftAssignmentDTO2);
        shiftAssignmentDTO1.setId(null);
        assertThat(shiftAssignmentDTO1).isNotEqualTo(shiftAssignmentDTO2);
    }
}

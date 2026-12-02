package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkShiftDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkShiftDTO.class);
        WorkShiftDTO workShiftDTO1 = new WorkShiftDTO();
        workShiftDTO1.setId(1L);
        WorkShiftDTO workShiftDTO2 = new WorkShiftDTO();
        assertThat(workShiftDTO1).isNotEqualTo(workShiftDTO2);
        workShiftDTO2.setId(workShiftDTO1.getId());
        assertThat(workShiftDTO1).isEqualTo(workShiftDTO2);
        workShiftDTO2.setId(2L);
        assertThat(workShiftDTO1).isNotEqualTo(workShiftDTO2);
        workShiftDTO1.setId(null);
        assertThat(workShiftDTO1).isNotEqualTo(workShiftDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SafetyOperationDayDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SafetyOperationDayDTO.class);
        SafetyOperationDayDTO safetyOperationDayDTO1 = new SafetyOperationDayDTO();
        safetyOperationDayDTO1.setId(1L);
        SafetyOperationDayDTO safetyOperationDayDTO2 = new SafetyOperationDayDTO();
        assertThat(safetyOperationDayDTO1).isNotEqualTo(safetyOperationDayDTO2);
        safetyOperationDayDTO2.setId(safetyOperationDayDTO1.getId());
        assertThat(safetyOperationDayDTO1).isEqualTo(safetyOperationDayDTO2);
        safetyOperationDayDTO2.setId(2L);
        assertThat(safetyOperationDayDTO1).isNotEqualTo(safetyOperationDayDTO2);
        safetyOperationDayDTO1.setId(null);
        assertThat(safetyOperationDayDTO1).isNotEqualTo(safetyOperationDayDTO2);
    }
}

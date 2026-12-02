package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OvertimeRegisterDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OvertimeRegisterDTO.class);
        OvertimeRegisterDTO overtimeRegisterDTO1 = new OvertimeRegisterDTO();
        overtimeRegisterDTO1.setId(1L);
        OvertimeRegisterDTO overtimeRegisterDTO2 = new OvertimeRegisterDTO();
        assertThat(overtimeRegisterDTO1).isNotEqualTo(overtimeRegisterDTO2);
        overtimeRegisterDTO2.setId(overtimeRegisterDTO1.getId());
        assertThat(overtimeRegisterDTO1).isEqualTo(overtimeRegisterDTO2);
        overtimeRegisterDTO2.setId(2L);
        assertThat(overtimeRegisterDTO1).isNotEqualTo(overtimeRegisterDTO2);
        overtimeRegisterDTO1.setId(null);
        assertThat(overtimeRegisterDTO1).isNotEqualTo(overtimeRegisterDTO2);
    }
}

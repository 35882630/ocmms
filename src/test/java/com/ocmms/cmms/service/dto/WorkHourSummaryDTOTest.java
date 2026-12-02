package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkHourSummaryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkHourSummaryDTO.class);
        WorkHourSummaryDTO workHourSummaryDTO1 = new WorkHourSummaryDTO();
        workHourSummaryDTO1.setId(1L);
        WorkHourSummaryDTO workHourSummaryDTO2 = new WorkHourSummaryDTO();
        assertThat(workHourSummaryDTO1).isNotEqualTo(workHourSummaryDTO2);
        workHourSummaryDTO2.setId(workHourSummaryDTO1.getId());
        assertThat(workHourSummaryDTO1).isEqualTo(workHourSummaryDTO2);
        workHourSummaryDTO2.setId(2L);
        assertThat(workHourSummaryDTO1).isNotEqualTo(workHourSummaryDTO2);
        workHourSummaryDTO1.setId(null);
        assertThat(workHourSummaryDTO1).isNotEqualTo(workHourSummaryDTO2);
    }
}

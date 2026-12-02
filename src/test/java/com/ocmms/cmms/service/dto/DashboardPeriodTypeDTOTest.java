package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardPeriodTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardPeriodTypeDTO.class);
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO1 = new DashboardPeriodTypeDTO();
        dashboardPeriodTypeDTO1.setId(1L);
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO2 = new DashboardPeriodTypeDTO();
        assertThat(dashboardPeriodTypeDTO1).isNotEqualTo(dashboardPeriodTypeDTO2);
        dashboardPeriodTypeDTO2.setId(dashboardPeriodTypeDTO1.getId());
        assertThat(dashboardPeriodTypeDTO1).isEqualTo(dashboardPeriodTypeDTO2);
        dashboardPeriodTypeDTO2.setId(2L);
        assertThat(dashboardPeriodTypeDTO1).isNotEqualTo(dashboardPeriodTypeDTO2);
        dashboardPeriodTypeDTO1.setId(null);
        assertThat(dashboardPeriodTypeDTO1).isNotEqualTo(dashboardPeriodTypeDTO2);
    }
}

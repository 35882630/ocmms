package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardChartTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardChartTypeDTO.class);
        DashboardChartTypeDTO dashboardChartTypeDTO1 = new DashboardChartTypeDTO();
        dashboardChartTypeDTO1.setId(1L);
        DashboardChartTypeDTO dashboardChartTypeDTO2 = new DashboardChartTypeDTO();
        assertThat(dashboardChartTypeDTO1).isNotEqualTo(dashboardChartTypeDTO2);
        dashboardChartTypeDTO2.setId(dashboardChartTypeDTO1.getId());
        assertThat(dashboardChartTypeDTO1).isEqualTo(dashboardChartTypeDTO2);
        dashboardChartTypeDTO2.setId(2L);
        assertThat(dashboardChartTypeDTO1).isNotEqualTo(dashboardChartTypeDTO2);
        dashboardChartTypeDTO1.setId(null);
        assertThat(dashboardChartTypeDTO1).isNotEqualTo(dashboardChartTypeDTO2);
    }
}

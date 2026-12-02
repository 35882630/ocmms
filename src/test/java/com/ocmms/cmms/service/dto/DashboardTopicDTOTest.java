package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardTopicDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardTopicDTO.class);
        DashboardTopicDTO dashboardTopicDTO1 = new DashboardTopicDTO();
        dashboardTopicDTO1.setId(1L);
        DashboardTopicDTO dashboardTopicDTO2 = new DashboardTopicDTO();
        assertThat(dashboardTopicDTO1).isNotEqualTo(dashboardTopicDTO2);
        dashboardTopicDTO2.setId(dashboardTopicDTO1.getId());
        assertThat(dashboardTopicDTO1).isEqualTo(dashboardTopicDTO2);
        dashboardTopicDTO2.setId(2L);
        assertThat(dashboardTopicDTO1).isNotEqualTo(dashboardTopicDTO2);
        dashboardTopicDTO1.setId(null);
        assertThat(dashboardTopicDTO1).isNotEqualTo(dashboardTopicDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardSubTopicDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardSubTopicDTO.class);
        DashboardSubTopicDTO dashboardSubTopicDTO1 = new DashboardSubTopicDTO();
        dashboardSubTopicDTO1.setId(1L);
        DashboardSubTopicDTO dashboardSubTopicDTO2 = new DashboardSubTopicDTO();
        assertThat(dashboardSubTopicDTO1).isNotEqualTo(dashboardSubTopicDTO2);
        dashboardSubTopicDTO2.setId(dashboardSubTopicDTO1.getId());
        assertThat(dashboardSubTopicDTO1).isEqualTo(dashboardSubTopicDTO2);
        dashboardSubTopicDTO2.setId(2L);
        assertThat(dashboardSubTopicDTO1).isNotEqualTo(dashboardSubTopicDTO2);
        dashboardSubTopicDTO1.setId(null);
        assertThat(dashboardSubTopicDTO1).isNotEqualTo(dashboardSubTopicDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardCarouselDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardCarouselDTO.class);
        DashboardCarouselDTO dashboardCarouselDTO1 = new DashboardCarouselDTO();
        dashboardCarouselDTO1.setId(1L);
        DashboardCarouselDTO dashboardCarouselDTO2 = new DashboardCarouselDTO();
        assertThat(dashboardCarouselDTO1).isNotEqualTo(dashboardCarouselDTO2);
        dashboardCarouselDTO2.setId(dashboardCarouselDTO1.getId());
        assertThat(dashboardCarouselDTO1).isEqualTo(dashboardCarouselDTO2);
        dashboardCarouselDTO2.setId(2L);
        assertThat(dashboardCarouselDTO1).isNotEqualTo(dashboardCarouselDTO2);
        dashboardCarouselDTO1.setId(null);
        assertThat(dashboardCarouselDTO1).isNotEqualTo(dashboardCarouselDTO2);
    }
}

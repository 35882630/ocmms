package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DashboardCarouselTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DashboardCarouselTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DashboardCarousel.class);
        DashboardCarousel dashboardCarousel1 = getDashboardCarouselSample1();
        DashboardCarousel dashboardCarousel2 = new DashboardCarousel();
        assertThat(dashboardCarousel1).isNotEqualTo(dashboardCarousel2);

        dashboardCarousel2.setId(dashboardCarousel1.getId());
        assertThat(dashboardCarousel1).isEqualTo(dashboardCarousel2);

        dashboardCarousel2 = getDashboardCarouselSample2();
        assertThat(dashboardCarousel1).isNotEqualTo(dashboardCarousel2);
    }
}

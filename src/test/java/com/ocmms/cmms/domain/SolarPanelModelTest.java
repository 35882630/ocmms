package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarPanelModelTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarPanelModelTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarPanelModel.class);
        SolarPanelModel solarPanelModel1 = getSolarPanelModelSample1();
        SolarPanelModel solarPanelModel2 = new SolarPanelModel();
        assertThat(solarPanelModel1).isNotEqualTo(solarPanelModel2);

        solarPanelModel2.setId(solarPanelModel1.getId());
        assertThat(solarPanelModel1).isEqualTo(solarPanelModel2);

        solarPanelModel2 = getSolarPanelModelSample2();
        assertThat(solarPanelModel1).isNotEqualTo(solarPanelModel2);
    }
}

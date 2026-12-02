package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarDcArrayTestSamples.*;
import static com.ocmms.cmms.domain.SolarInverterTestSamples.*;
import static com.ocmms.cmms.domain.SolarPanelModelTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarDcArrayTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarDcArray.class);
        SolarDcArray solarDcArray1 = getSolarDcArraySample1();
        SolarDcArray solarDcArray2 = new SolarDcArray();
        assertThat(solarDcArray1).isNotEqualTo(solarDcArray2);

        solarDcArray2.setId(solarDcArray1.getId());
        assertThat(solarDcArray1).isEqualTo(solarDcArray2);

        solarDcArray2 = getSolarDcArraySample2();
        assertThat(solarDcArray1).isNotEqualTo(solarDcArray2);
    }

    @Test
    void inverterTest() {
        SolarDcArray solarDcArray = getSolarDcArrayRandomSampleGenerator();
        SolarInverter solarInverterBack = getSolarInverterRandomSampleGenerator();

        solarDcArray.setInverter(solarInverterBack);
        assertThat(solarDcArray.getInverter()).isEqualTo(solarInverterBack);

        solarDcArray.inverter(null);
        assertThat(solarDcArray.getInverter()).isNull();
    }

    @Test
    void panelModelTest() {
        SolarDcArray solarDcArray = getSolarDcArrayRandomSampleGenerator();
        SolarPanelModel solarPanelModelBack = getSolarPanelModelRandomSampleGenerator();

        solarDcArray.setPanelModel(solarPanelModelBack);
        assertThat(solarDcArray.getPanelModel()).isEqualTo(solarPanelModelBack);

        solarDcArray.panelModel(null);
        assertThat(solarDcArray.getPanelModel()).isNull();
    }
}

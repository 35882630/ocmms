package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarInverterRealtimeDataTestSamples.*;
import static com.ocmms.cmms.domain.SolarInverterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarInverterRealtimeDataTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarInverterRealtimeData.class);
        SolarInverterRealtimeData solarInverterRealtimeData1 = getSolarInverterRealtimeDataSample1();
        SolarInverterRealtimeData solarInverterRealtimeData2 = new SolarInverterRealtimeData();
        assertThat(solarInverterRealtimeData1).isNotEqualTo(solarInverterRealtimeData2);

        solarInverterRealtimeData2.setId(solarInverterRealtimeData1.getId());
        assertThat(solarInverterRealtimeData1).isEqualTo(solarInverterRealtimeData2);

        solarInverterRealtimeData2 = getSolarInverterRealtimeDataSample2();
        assertThat(solarInverterRealtimeData1).isNotEqualTo(solarInverterRealtimeData2);
    }

    @Test
    void inverterTest() {
        SolarInverterRealtimeData solarInverterRealtimeData = getSolarInverterRealtimeDataRandomSampleGenerator();
        SolarInverter solarInverterBack = getSolarInverterRandomSampleGenerator();

        solarInverterRealtimeData.setInverter(solarInverterBack);
        assertThat(solarInverterRealtimeData.getInverter()).isEqualTo(solarInverterBack);

        solarInverterRealtimeData.inverter(null);
        assertThat(solarInverterRealtimeData.getInverter()).isNull();
    }
}

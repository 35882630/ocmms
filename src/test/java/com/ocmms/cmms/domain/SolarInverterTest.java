package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarInverterTestSamples.*;
import static com.ocmms.cmms.domain.SolarPowerStationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarInverterTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarInverter.class);
        SolarInverter solarInverter1 = getSolarInverterSample1();
        SolarInverter solarInverter2 = new SolarInverter();
        assertThat(solarInverter1).isNotEqualTo(solarInverter2);

        solarInverter2.setId(solarInverter1.getId());
        assertThat(solarInverter1).isEqualTo(solarInverter2);

        solarInverter2 = getSolarInverterSample2();
        assertThat(solarInverter1).isNotEqualTo(solarInverter2);
    }

    @Test
    void stationTest() {
        SolarInverter solarInverter = getSolarInverterRandomSampleGenerator();
        SolarPowerStation solarPowerStationBack = getSolarPowerStationRandomSampleGenerator();

        solarInverter.setStation(solarPowerStationBack);
        assertThat(solarInverter.getStation()).isEqualTo(solarPowerStationBack);

        solarInverter.station(null);
        assertThat(solarInverter.getStation()).isNull();
    }
}

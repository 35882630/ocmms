package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarPowerStationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarPowerStationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarPowerStation.class);
        SolarPowerStation solarPowerStation1 = getSolarPowerStationSample1();
        SolarPowerStation solarPowerStation2 = new SolarPowerStation();
        assertThat(solarPowerStation1).isNotEqualTo(solarPowerStation2);

        solarPowerStation2.setId(solarPowerStation1.getId());
        assertThat(solarPowerStation1).isEqualTo(solarPowerStation2);

        solarPowerStation2 = getSolarPowerStationSample2();
        assertThat(solarPowerStation1).isNotEqualTo(solarPowerStation2);
    }
}

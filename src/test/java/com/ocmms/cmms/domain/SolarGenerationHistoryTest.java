package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarGenerationHistoryTestSamples.*;
import static com.ocmms.cmms.domain.SolarInverterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarGenerationHistoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarGenerationHistory.class);
        SolarGenerationHistory solarGenerationHistory1 = getSolarGenerationHistorySample1();
        SolarGenerationHistory solarGenerationHistory2 = new SolarGenerationHistory();
        assertThat(solarGenerationHistory1).isNotEqualTo(solarGenerationHistory2);

        solarGenerationHistory2.setId(solarGenerationHistory1.getId());
        assertThat(solarGenerationHistory1).isEqualTo(solarGenerationHistory2);

        solarGenerationHistory2 = getSolarGenerationHistorySample2();
        assertThat(solarGenerationHistory1).isNotEqualTo(solarGenerationHistory2);
    }

    @Test
    void inverterTest() {
        SolarGenerationHistory solarGenerationHistory = getSolarGenerationHistoryRandomSampleGenerator();
        SolarInverter solarInverterBack = getSolarInverterRandomSampleGenerator();

        solarGenerationHistory.setInverter(solarInverterBack);
        assertThat(solarGenerationHistory.getInverter()).isEqualTo(solarInverterBack);

        solarGenerationHistory.inverter(null);
        assertThat(solarGenerationHistory.getInverter()).isNull();
    }
}

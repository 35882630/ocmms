package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarDcArrayRealtimeDataTestSamples.*;
import static com.ocmms.cmms.domain.SolarDcArrayTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarDcArrayRealtimeDataTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarDcArrayRealtimeData.class);
        SolarDcArrayRealtimeData solarDcArrayRealtimeData1 = getSolarDcArrayRealtimeDataSample1();
        SolarDcArrayRealtimeData solarDcArrayRealtimeData2 = new SolarDcArrayRealtimeData();
        assertThat(solarDcArrayRealtimeData1).isNotEqualTo(solarDcArrayRealtimeData2);

        solarDcArrayRealtimeData2.setId(solarDcArrayRealtimeData1.getId());
        assertThat(solarDcArrayRealtimeData1).isEqualTo(solarDcArrayRealtimeData2);

        solarDcArrayRealtimeData2 = getSolarDcArrayRealtimeDataSample2();
        assertThat(solarDcArrayRealtimeData1).isNotEqualTo(solarDcArrayRealtimeData2);
    }

    @Test
    void dcArrayTest() {
        SolarDcArrayRealtimeData solarDcArrayRealtimeData = getSolarDcArrayRealtimeDataRandomSampleGenerator();
        SolarDcArray solarDcArrayBack = getSolarDcArrayRandomSampleGenerator();

        solarDcArrayRealtimeData.setDcArray(solarDcArrayBack);
        assertThat(solarDcArrayRealtimeData.getDcArray()).isEqualTo(solarDcArrayBack);

        solarDcArrayRealtimeData.dcArray(null);
        assertThat(solarDcArrayRealtimeData.getDcArray()).isNull();
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SolarDcArrayTestSamples.*;
import static com.ocmms.cmms.domain.SolarFaultDiagnosisTestSamples.*;
import static com.ocmms.cmms.domain.SolarInverterTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarFaultDiagnosisTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarFaultDiagnosis.class);
        SolarFaultDiagnosis solarFaultDiagnosis1 = getSolarFaultDiagnosisSample1();
        SolarFaultDiagnosis solarFaultDiagnosis2 = new SolarFaultDiagnosis();
        assertThat(solarFaultDiagnosis1).isNotEqualTo(solarFaultDiagnosis2);

        solarFaultDiagnosis2.setId(solarFaultDiagnosis1.getId());
        assertThat(solarFaultDiagnosis1).isEqualTo(solarFaultDiagnosis2);

        solarFaultDiagnosis2 = getSolarFaultDiagnosisSample2();
        assertThat(solarFaultDiagnosis1).isNotEqualTo(solarFaultDiagnosis2);
    }

    @Test
    void inverterTest() {
        SolarFaultDiagnosis solarFaultDiagnosis = getSolarFaultDiagnosisRandomSampleGenerator();
        SolarInverter solarInverterBack = getSolarInverterRandomSampleGenerator();

        solarFaultDiagnosis.setInverter(solarInverterBack);
        assertThat(solarFaultDiagnosis.getInverter()).isEqualTo(solarInverterBack);

        solarFaultDiagnosis.inverter(null);
        assertThat(solarFaultDiagnosis.getInverter()).isNull();
    }

    @Test
    void dcArrayTest() {
        SolarFaultDiagnosis solarFaultDiagnosis = getSolarFaultDiagnosisRandomSampleGenerator();
        SolarDcArray solarDcArrayBack = getSolarDcArrayRandomSampleGenerator();

        solarFaultDiagnosis.setDcArray(solarDcArrayBack);
        assertThat(solarFaultDiagnosis.getDcArray()).isEqualTo(solarDcArrayBack);

        solarFaultDiagnosis.dcArray(null);
        assertThat(solarFaultDiagnosis.getDcArray()).isNull();
    }
}

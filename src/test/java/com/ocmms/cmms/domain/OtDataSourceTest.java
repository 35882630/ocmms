package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OtDataSourceTestSamples.*;
import static com.ocmms.cmms.domain.OtDeviceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OtDataSourceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OtDataSource.class);
        OtDataSource otDataSource1 = getOtDataSourceSample1();
        OtDataSource otDataSource2 = new OtDataSource();
        assertThat(otDataSource1).isNotEqualTo(otDataSource2);

        otDataSource2.setId(otDataSource1.getId());
        assertThat(otDataSource1).isEqualTo(otDataSource2);

        otDataSource2 = getOtDataSourceSample2();
        assertThat(otDataSource1).isNotEqualTo(otDataSource2);
    }

    @Test
    void otDeviceTest() {
        OtDataSource otDataSource = getOtDataSourceRandomSampleGenerator();
        OtDevice otDeviceBack = getOtDeviceRandomSampleGenerator();

        otDataSource.setOtDevice(otDeviceBack);
        assertThat(otDataSource.getOtDevice()).isEqualTo(otDeviceBack);

        otDataSource.otDevice(null);
        assertThat(otDataSource.getOtDevice()).isNull();
    }
}

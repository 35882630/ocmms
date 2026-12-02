package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OtDeviceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OtDeviceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OtDevice.class);
        OtDevice otDevice1 = getOtDeviceSample1();
        OtDevice otDevice2 = new OtDevice();
        assertThat(otDevice1).isNotEqualTo(otDevice2);

        otDevice2.setId(otDevice1.getId());
        assertThat(otDevice1).isEqualTo(otDevice2);

        otDevice2 = getOtDeviceSample2();
        assertThat(otDevice1).isNotEqualTo(otDevice2);
    }
}

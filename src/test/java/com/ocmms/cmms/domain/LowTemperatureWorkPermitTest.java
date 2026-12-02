package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LowTemperatureWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LowTemperatureWorkPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LowTemperatureWorkPermit.class);
        LowTemperatureWorkPermit lowTemperatureWorkPermit1 = getLowTemperatureWorkPermitSample1();
        LowTemperatureWorkPermit lowTemperatureWorkPermit2 = new LowTemperatureWorkPermit();
        assertThat(lowTemperatureWorkPermit1).isNotEqualTo(lowTemperatureWorkPermit2);

        lowTemperatureWorkPermit2.setId(lowTemperatureWorkPermit1.getId());
        assertThat(lowTemperatureWorkPermit1).isEqualTo(lowTemperatureWorkPermit2);

        lowTemperatureWorkPermit2 = getLowTemperatureWorkPermitSample2();
        assertThat(lowTemperatureWorkPermit1).isNotEqualTo(lowTemperatureWorkPermit2);
    }

    @Test
    void workPermitTest() {
        LowTemperatureWorkPermit lowTemperatureWorkPermit = getLowTemperatureWorkPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        lowTemperatureWorkPermit.setWorkPermit(workPermitBack);
        assertThat(lowTemperatureWorkPermit.getWorkPermit()).isEqualTo(workPermitBack);

        lowTemperatureWorkPermit.workPermit(null);
        assertThat(lowTemperatureWorkPermit.getWorkPermit()).isNull();
    }
}

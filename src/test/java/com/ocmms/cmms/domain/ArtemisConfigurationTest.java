package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ArtemisConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArtemisConfigurationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ArtemisConfiguration.class);
        ArtemisConfiguration artemisConfiguration1 = getArtemisConfigurationSample1();
        ArtemisConfiguration artemisConfiguration2 = new ArtemisConfiguration();
        assertThat(artemisConfiguration1).isNotEqualTo(artemisConfiguration2);

        artemisConfiguration2.setId(artemisConfiguration1.getId());
        assertThat(artemisConfiguration1).isEqualTo(artemisConfiguration2);

        artemisConfiguration2 = getArtemisConfigurationSample2();
        assertThat(artemisConfiguration1).isNotEqualTo(artemisConfiguration2);
    }
}

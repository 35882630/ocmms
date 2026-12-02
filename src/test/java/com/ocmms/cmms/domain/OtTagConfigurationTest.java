package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OtDataSourceTestSamples.*;
import static com.ocmms.cmms.domain.OtTagConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OtTagConfigurationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OtTagConfiguration.class);
        OtTagConfiguration otTagConfiguration1 = getOtTagConfigurationSample1();
        OtTagConfiguration otTagConfiguration2 = new OtTagConfiguration();
        assertThat(otTagConfiguration1).isNotEqualTo(otTagConfiguration2);

        otTagConfiguration2.setId(otTagConfiguration1.getId());
        assertThat(otTagConfiguration1).isEqualTo(otTagConfiguration2);

        otTagConfiguration2 = getOtTagConfigurationSample2();
        assertThat(otTagConfiguration1).isNotEqualTo(otTagConfiguration2);
    }

    @Test
    void dataSourceTest() {
        OtTagConfiguration otTagConfiguration = getOtTagConfigurationRandomSampleGenerator();
        OtDataSource otDataSourceBack = getOtDataSourceRandomSampleGenerator();

        otTagConfiguration.setDataSource(otDataSourceBack);
        assertThat(otTagConfiguration.getDataSource()).isEqualTo(otDataSourceBack);

        otTagConfiguration.dataSource(null);
        assertThat(otTagConfiguration.getDataSource()).isNull();
    }
}

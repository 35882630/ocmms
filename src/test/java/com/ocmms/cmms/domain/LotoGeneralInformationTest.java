package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LotoGeneralInformationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoGeneralInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoGeneralInformation.class);
        LotoGeneralInformation lotoGeneralInformation1 = getLotoGeneralInformationSample1();
        LotoGeneralInformation lotoGeneralInformation2 = new LotoGeneralInformation();
        assertThat(lotoGeneralInformation1).isNotEqualTo(lotoGeneralInformation2);

        lotoGeneralInformation2.setId(lotoGeneralInformation1.getId());
        assertThat(lotoGeneralInformation1).isEqualTo(lotoGeneralInformation2);

        lotoGeneralInformation2 = getLotoGeneralInformationSample2();
        assertThat(lotoGeneralInformation1).isNotEqualTo(lotoGeneralInformation2);
    }
}

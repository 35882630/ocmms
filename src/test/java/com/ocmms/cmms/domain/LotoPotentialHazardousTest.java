package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LotoPotentialHazardousTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoPotentialHazardousTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoPotentialHazardous.class);
        LotoPotentialHazardous lotoPotentialHazardous1 = getLotoPotentialHazardousSample1();
        LotoPotentialHazardous lotoPotentialHazardous2 = new LotoPotentialHazardous();
        assertThat(lotoPotentialHazardous1).isNotEqualTo(lotoPotentialHazardous2);

        lotoPotentialHazardous2.setId(lotoPotentialHazardous1.getId());
        assertThat(lotoPotentialHazardous1).isEqualTo(lotoPotentialHazardous2);

        lotoPotentialHazardous2 = getLotoPotentialHazardousSample2();
        assertThat(lotoPotentialHazardous1).isNotEqualTo(lotoPotentialHazardous2);
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.RadiationWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RadiationWorkPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RadiationWorkPermit.class);
        RadiationWorkPermit radiationWorkPermit1 = getRadiationWorkPermitSample1();
        RadiationWorkPermit radiationWorkPermit2 = new RadiationWorkPermit();
        assertThat(radiationWorkPermit1).isNotEqualTo(radiationWorkPermit2);

        radiationWorkPermit2.setId(radiationWorkPermit1.getId());
        assertThat(radiationWorkPermit1).isEqualTo(radiationWorkPermit2);

        radiationWorkPermit2 = getRadiationWorkPermitSample2();
        assertThat(radiationWorkPermit1).isNotEqualTo(radiationWorkPermit2);
    }

    @Test
    void workPermitTest() {
        RadiationWorkPermit radiationWorkPermit = getRadiationWorkPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        radiationWorkPermit.setWorkPermit(workPermitBack);
        assertThat(radiationWorkPermit.getWorkPermit()).isEqualTo(workPermitBack);

        radiationWorkPermit.workPermit(null);
        assertThat(radiationWorkPermit.getWorkPermit()).isNull();
    }
}

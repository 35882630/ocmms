package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LiftingWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LiftingWorkPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LiftingWorkPermit.class);
        LiftingWorkPermit liftingWorkPermit1 = getLiftingWorkPermitSample1();
        LiftingWorkPermit liftingWorkPermit2 = new LiftingWorkPermit();
        assertThat(liftingWorkPermit1).isNotEqualTo(liftingWorkPermit2);

        liftingWorkPermit2.setId(liftingWorkPermit1.getId());
        assertThat(liftingWorkPermit1).isEqualTo(liftingWorkPermit2);

        liftingWorkPermit2 = getLiftingWorkPermitSample2();
        assertThat(liftingWorkPermit1).isNotEqualTo(liftingWorkPermit2);
    }

    @Test
    void workPermitTest() {
        LiftingWorkPermit liftingWorkPermit = getLiftingWorkPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        liftingWorkPermit.setWorkPermit(workPermitBack);
        assertThat(liftingWorkPermit.getWorkPermit()).isEqualTo(workPermitBack);

        liftingWorkPermit.workPermit(null);
        assertThat(liftingWorkPermit.getWorkPermit()).isNull();
    }
}

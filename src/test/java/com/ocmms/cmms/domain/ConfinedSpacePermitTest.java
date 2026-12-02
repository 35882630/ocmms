package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ConfinedSpacePermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ConfinedSpacePermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ConfinedSpacePermit.class);
        ConfinedSpacePermit confinedSpacePermit1 = getConfinedSpacePermitSample1();
        ConfinedSpacePermit confinedSpacePermit2 = new ConfinedSpacePermit();
        assertThat(confinedSpacePermit1).isNotEqualTo(confinedSpacePermit2);

        confinedSpacePermit2.setId(confinedSpacePermit1.getId());
        assertThat(confinedSpacePermit1).isEqualTo(confinedSpacePermit2);

        confinedSpacePermit2 = getConfinedSpacePermitSample2();
        assertThat(confinedSpacePermit1).isNotEqualTo(confinedSpacePermit2);
    }

    @Test
    void workPermitTest() {
        ConfinedSpacePermit confinedSpacePermit = getConfinedSpacePermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        confinedSpacePermit.setWorkPermit(workPermitBack);
        assertThat(confinedSpacePermit.getWorkPermit()).isEqualTo(workPermitBack);

        confinedSpacePermit.workPermit(null);
        assertThat(confinedSpacePermit.getWorkPermit()).isNull();
    }
}

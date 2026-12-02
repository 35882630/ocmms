package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ExcavationPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ExcavationPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ExcavationPermit.class);
        ExcavationPermit excavationPermit1 = getExcavationPermitSample1();
        ExcavationPermit excavationPermit2 = new ExcavationPermit();
        assertThat(excavationPermit1).isNotEqualTo(excavationPermit2);

        excavationPermit2.setId(excavationPermit1.getId());
        assertThat(excavationPermit1).isEqualTo(excavationPermit2);

        excavationPermit2 = getExcavationPermitSample2();
        assertThat(excavationPermit1).isNotEqualTo(excavationPermit2);
    }

    @Test
    void workPermitTest() {
        ExcavationPermit excavationPermit = getExcavationPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        excavationPermit.setWorkPermit(workPermitBack);
        assertThat(excavationPermit.getWorkPermit()).isEqualTo(workPermitBack);

        excavationPermit.workPermit(null);
        assertThat(excavationPermit.getWorkPermit()).isNull();
    }
}

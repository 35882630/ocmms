package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.WorkAtHeightPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkAtHeightPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkAtHeightPermit.class);
        WorkAtHeightPermit workAtHeightPermit1 = getWorkAtHeightPermitSample1();
        WorkAtHeightPermit workAtHeightPermit2 = new WorkAtHeightPermit();
        assertThat(workAtHeightPermit1).isNotEqualTo(workAtHeightPermit2);

        workAtHeightPermit2.setId(workAtHeightPermit1.getId());
        assertThat(workAtHeightPermit1).isEqualTo(workAtHeightPermit2);

        workAtHeightPermit2 = getWorkAtHeightPermitSample2();
        assertThat(workAtHeightPermit1).isNotEqualTo(workAtHeightPermit2);
    }

    @Test
    void workPermitTest() {
        WorkAtHeightPermit workAtHeightPermit = getWorkAtHeightPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        workAtHeightPermit.setWorkPermit(workPermitBack);
        assertThat(workAtHeightPermit.getWorkPermit()).isEqualTo(workPermitBack);

        workAtHeightPermit.workPermit(null);
        assertThat(workAtHeightPermit.getWorkPermit()).isNull();
    }
}

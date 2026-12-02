package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.HotWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HotWorkPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HotWorkPermit.class);
        HotWorkPermit hotWorkPermit1 = getHotWorkPermitSample1();
        HotWorkPermit hotWorkPermit2 = new HotWorkPermit();
        assertThat(hotWorkPermit1).isNotEqualTo(hotWorkPermit2);

        hotWorkPermit2.setId(hotWorkPermit1.getId());
        assertThat(hotWorkPermit1).isEqualTo(hotWorkPermit2);

        hotWorkPermit2 = getHotWorkPermitSample2();
        assertThat(hotWorkPermit1).isNotEqualTo(hotWorkPermit2);
    }

    @Test
    void workPermitTest() {
        HotWorkPermit hotWorkPermit = getHotWorkPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        hotWorkPermit.setWorkPermit(workPermitBack);
        assertThat(hotWorkPermit.getWorkPermit()).isEqualTo(workPermitBack);

        hotWorkPermit.workPermit(null);
        assertThat(hotWorkPermit.getWorkPermit()).isNull();
    }
}

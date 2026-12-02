package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ElectricalWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ElectricalWorkPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ElectricalWorkPermit.class);
        ElectricalWorkPermit electricalWorkPermit1 = getElectricalWorkPermitSample1();
        ElectricalWorkPermit electricalWorkPermit2 = new ElectricalWorkPermit();
        assertThat(electricalWorkPermit1).isNotEqualTo(electricalWorkPermit2);

        electricalWorkPermit2.setId(electricalWorkPermit1.getId());
        assertThat(electricalWorkPermit1).isEqualTo(electricalWorkPermit2);

        electricalWorkPermit2 = getElectricalWorkPermitSample2();
        assertThat(electricalWorkPermit1).isNotEqualTo(electricalWorkPermit2);
    }

    @Test
    void workPermitTest() {
        ElectricalWorkPermit electricalWorkPermit = getElectricalWorkPermitRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        electricalWorkPermit.setWorkPermit(workPermitBack);
        assertThat(electricalWorkPermit.getWorkPermit()).isEqualTo(workPermitBack);

        electricalWorkPermit.workPermit(null);
        assertThat(electricalWorkPermit.getWorkPermit()).isNull();
    }
}

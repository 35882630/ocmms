package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OverhaulStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OverhaulStandardTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OverhaulStandard.class);
        OverhaulStandard overhaulStandard1 = getOverhaulStandardSample1();
        OverhaulStandard overhaulStandard2 = new OverhaulStandard();
        assertThat(overhaulStandard1).isNotEqualTo(overhaulStandard2);

        overhaulStandard2.setId(overhaulStandard1.getId());
        assertThat(overhaulStandard1).isEqualTo(overhaulStandard2);

        overhaulStandard2 = getOverhaulStandardSample2();
        assertThat(overhaulStandard1).isNotEqualTo(overhaulStandard2);
    }
}

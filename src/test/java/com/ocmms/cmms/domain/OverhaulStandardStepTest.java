package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OverhaulStandardStepTestSamples.*;
import static com.ocmms.cmms.domain.OverhaulStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OverhaulStandardStepTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OverhaulStandardStep.class);
        OverhaulStandardStep overhaulStandardStep1 = getOverhaulStandardStepSample1();
        OverhaulStandardStep overhaulStandardStep2 = new OverhaulStandardStep();
        assertThat(overhaulStandardStep1).isNotEqualTo(overhaulStandardStep2);

        overhaulStandardStep2.setId(overhaulStandardStep1.getId());
        assertThat(overhaulStandardStep1).isEqualTo(overhaulStandardStep2);

        overhaulStandardStep2 = getOverhaulStandardStepSample2();
        assertThat(overhaulStandardStep1).isNotEqualTo(overhaulStandardStep2);
    }

    @Test
    void standardTest() {
        OverhaulStandardStep overhaulStandardStep = getOverhaulStandardStepRandomSampleGenerator();
        OverhaulStandard overhaulStandardBack = getOverhaulStandardRandomSampleGenerator();

        overhaulStandardStep.setStandard(overhaulStandardBack);
        assertThat(overhaulStandardStep.getStandard()).isEqualTo(overhaulStandardBack);

        overhaulStandardStep.standard(null);
        assertThat(overhaulStandardStep.getStandard()).isNull();
    }
}

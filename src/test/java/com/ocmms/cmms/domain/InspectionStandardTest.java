package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.InspectionStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InspectionStandardTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InspectionStandard.class);
        InspectionStandard inspectionStandard1 = getInspectionStandardSample1();
        InspectionStandard inspectionStandard2 = new InspectionStandard();
        assertThat(inspectionStandard1).isNotEqualTo(inspectionStandard2);

        inspectionStandard2.setId(inspectionStandard1.getId());
        assertThat(inspectionStandard1).isEqualTo(inspectionStandard2);

        inspectionStandard2 = getInspectionStandardSample2();
        assertThat(inspectionStandard1).isNotEqualTo(inspectionStandard2);
    }
}

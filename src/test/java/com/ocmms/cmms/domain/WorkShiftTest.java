package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.WorkShiftTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkShiftTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkShift.class);
        WorkShift workShift1 = getWorkShiftSample1();
        WorkShift workShift2 = new WorkShift();
        assertThat(workShift1).isNotEqualTo(workShift2);

        workShift2.setId(workShift1.getId());
        assertThat(workShift1).isEqualTo(workShift2);

        workShift2 = getWorkShiftSample2();
        assertThat(workShift1).isNotEqualTo(workShift2);
    }
}

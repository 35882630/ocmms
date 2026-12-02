package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SafetyOperationDayTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SafetyOperationDayTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SafetyOperationDay.class);
        SafetyOperationDay safetyOperationDay1 = getSafetyOperationDaySample1();
        SafetyOperationDay safetyOperationDay2 = new SafetyOperationDay();
        assertThat(safetyOperationDay1).isNotEqualTo(safetyOperationDay2);

        safetyOperationDay2.setId(safetyOperationDay1.getId());
        assertThat(safetyOperationDay1).isEqualTo(safetyOperationDay2);

        safetyOperationDay2 = getSafetyOperationDaySample2();
        assertThat(safetyOperationDay1).isNotEqualTo(safetyOperationDay2);
    }
}

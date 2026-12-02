package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EhssCriticalTypeTestSamples.*;
import static com.ocmms.cmms.domain.EhssCriticalTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EhssCriticalTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EhssCriticalType.class);
        EhssCriticalType ehssCriticalType1 = getEhssCriticalTypeSample1();
        EhssCriticalType ehssCriticalType2 = new EhssCriticalType();
        assertThat(ehssCriticalType1).isNotEqualTo(ehssCriticalType2);

        ehssCriticalType2.setId(ehssCriticalType1.getId());
        assertThat(ehssCriticalType1).isEqualTo(ehssCriticalType2);

        ehssCriticalType2 = getEhssCriticalTypeSample2();
        assertThat(ehssCriticalType1).isNotEqualTo(ehssCriticalType2);
    }

    @Test
    void parentCriticalTypeTest() {
        EhssCriticalType ehssCriticalType = getEhssCriticalTypeRandomSampleGenerator();
        EhssCriticalType ehssCriticalTypeBack = getEhssCriticalTypeRandomSampleGenerator();

        ehssCriticalType.setParentCriticalType(ehssCriticalTypeBack);
        assertThat(ehssCriticalType.getParentCriticalType()).isEqualTo(ehssCriticalTypeBack);

        ehssCriticalType.parentCriticalType(null);
        assertThat(ehssCriticalType.getParentCriticalType()).isNull();
    }
}

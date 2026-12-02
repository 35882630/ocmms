package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PpeTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PpeTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PpeType.class);
        PpeType ppeType1 = getPpeTypeSample1();
        PpeType ppeType2 = new PpeType();
        assertThat(ppeType1).isNotEqualTo(ppeType2);

        ppeType2.setId(ppeType1.getId());
        assertThat(ppeType1).isEqualTo(ppeType2);

        ppeType2 = getPpeTypeSample2();
        assertThat(ppeType1).isNotEqualTo(ppeType2);
    }
}

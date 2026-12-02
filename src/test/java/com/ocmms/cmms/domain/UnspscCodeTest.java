package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.UnspscCodeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UnspscCodeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(UnspscCode.class);
        UnspscCode unspscCode1 = getUnspscCodeSample1();
        UnspscCode unspscCode2 = new UnspscCode();
        assertThat(unspscCode1).isNotEqualTo(unspscCode2);

        unspscCode2.setId(unspscCode1.getId());
        assertThat(unspscCode1).isEqualTo(unspscCode2);

        unspscCode2 = getUnspscCodeSample2();
        assertThat(unspscCode1).isNotEqualTo(unspscCode2);
    }
}

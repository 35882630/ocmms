package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.InstockTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InstockTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InstockType.class);
        InstockType instockType1 = getInstockTypeSample1();
        InstockType instockType2 = new InstockType();
        assertThat(instockType1).isNotEqualTo(instockType2);

        instockType2.setId(instockType1.getId());
        assertThat(instockType1).isEqualTo(instockType2);

        instockType2 = getInstockTypeSample2();
        assertThat(instockType1).isNotEqualTo(instockType2);
    }
}

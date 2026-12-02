package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AbcIndicatorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AbcIndicatorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AbcIndicator.class);
        AbcIndicator abcIndicator1 = getAbcIndicatorSample1();
        AbcIndicator abcIndicator2 = new AbcIndicator();
        assertThat(abcIndicator1).isNotEqualTo(abcIndicator2);

        abcIndicator2.setId(abcIndicator1.getId());
        assertThat(abcIndicator1).isEqualTo(abcIndicator2);

        abcIndicator2 = getAbcIndicatorSample2();
        assertThat(abcIndicator1).isNotEqualTo(abcIndicator2);
    }
}

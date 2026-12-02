package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.RegulatoryTypeTestSamples.*;
import static com.ocmms.cmms.domain.RegulatoryTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RegulatoryTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RegulatoryType.class);
        RegulatoryType regulatoryType1 = getRegulatoryTypeSample1();
        RegulatoryType regulatoryType2 = new RegulatoryType();
        assertThat(regulatoryType1).isNotEqualTo(regulatoryType2);

        regulatoryType2.setId(regulatoryType1.getId());
        assertThat(regulatoryType1).isEqualTo(regulatoryType2);

        regulatoryType2 = getRegulatoryTypeSample2();
        assertThat(regulatoryType1).isNotEqualTo(regulatoryType2);
    }

    @Test
    void parentTypeTest() {
        RegulatoryType regulatoryType = getRegulatoryTypeRandomSampleGenerator();
        RegulatoryType regulatoryTypeBack = getRegulatoryTypeRandomSampleGenerator();

        regulatoryType.setParentType(regulatoryTypeBack);
        assertThat(regulatoryType.getParentType()).isEqualTo(regulatoryTypeBack);

        regulatoryType.parentType(null);
        assertThat(regulatoryType.getParentType()).isNull();
    }
}

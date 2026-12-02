package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.InspectionStandardItemTestSamples.*;
import static com.ocmms.cmms.domain.InspectionStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InspectionStandardItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InspectionStandardItem.class);
        InspectionStandardItem inspectionStandardItem1 = getInspectionStandardItemSample1();
        InspectionStandardItem inspectionStandardItem2 = new InspectionStandardItem();
        assertThat(inspectionStandardItem1).isNotEqualTo(inspectionStandardItem2);

        inspectionStandardItem2.setId(inspectionStandardItem1.getId());
        assertThat(inspectionStandardItem1).isEqualTo(inspectionStandardItem2);

        inspectionStandardItem2 = getInspectionStandardItemSample2();
        assertThat(inspectionStandardItem1).isNotEqualTo(inspectionStandardItem2);
    }

    @Test
    void standardTest() {
        InspectionStandardItem inspectionStandardItem = getInspectionStandardItemRandomSampleGenerator();
        InspectionStandard inspectionStandardBack = getInspectionStandardRandomSampleGenerator();

        inspectionStandardItem.setStandard(inspectionStandardBack);
        assertThat(inspectionStandardItem.getStandard()).isEqualTo(inspectionStandardBack);

        inspectionStandardItem.standard(null);
        assertThat(inspectionStandardItem.getStandard()).isNull();
    }
}

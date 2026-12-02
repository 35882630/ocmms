package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentTypeTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EquipmentTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EquipmentType.class);
        EquipmentType equipmentType1 = getEquipmentTypeSample1();
        EquipmentType equipmentType2 = new EquipmentType();
        assertThat(equipmentType1).isNotEqualTo(equipmentType2);

        equipmentType2.setId(equipmentType1.getId());
        assertThat(equipmentType1).isEqualTo(equipmentType2);

        equipmentType2 = getEquipmentTypeSample2();
        assertThat(equipmentType1).isNotEqualTo(equipmentType2);
    }

    @Test
    void parentEquipmentTypeTest() {
        EquipmentType equipmentType = getEquipmentTypeRandomSampleGenerator();
        EquipmentType equipmentTypeBack = getEquipmentTypeRandomSampleGenerator();

        equipmentType.setParentEquipmentType(equipmentTypeBack);
        assertThat(equipmentType.getParentEquipmentType()).isEqualTo(equipmentTypeBack);

        equipmentType.parentEquipmentType(null);
        assertThat(equipmentType.getParentEquipmentType()).isNull();
    }
}

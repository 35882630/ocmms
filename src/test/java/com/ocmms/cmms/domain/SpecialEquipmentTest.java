package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SpecialEquipmentTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SpecialEquipmentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SpecialEquipment.class);
        SpecialEquipment specialEquipment1 = getSpecialEquipmentSample1();
        SpecialEquipment specialEquipment2 = new SpecialEquipment();
        assertThat(specialEquipment1).isNotEqualTo(specialEquipment2);

        specialEquipment2.setId(specialEquipment1.getId());
        assertThat(specialEquipment1).isEqualTo(specialEquipment2);

        specialEquipment2 = getSpecialEquipmentSample2();
        assertThat(specialEquipment1).isNotEqualTo(specialEquipment2);
    }
}

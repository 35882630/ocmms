package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentStatusTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EquipmentStatusTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EquipmentStatus.class);
        EquipmentStatus equipmentStatus1 = getEquipmentStatusSample1();
        EquipmentStatus equipmentStatus2 = new EquipmentStatus();
        assertThat(equipmentStatus1).isNotEqualTo(equipmentStatus2);

        equipmentStatus2.setId(equipmentStatus1.getId());
        assertThat(equipmentStatus1).isEqualTo(equipmentStatus2);

        equipmentStatus2 = getEquipmentStatusSample2();
        assertThat(equipmentStatus1).isNotEqualTo(equipmentStatus2);
    }
}

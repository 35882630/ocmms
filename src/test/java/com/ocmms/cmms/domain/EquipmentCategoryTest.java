package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentCategoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EquipmentCategoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EquipmentCategory.class);
        EquipmentCategory equipmentCategory1 = getEquipmentCategorySample1();
        EquipmentCategory equipmentCategory2 = new EquipmentCategory();
        assertThat(equipmentCategory1).isNotEqualTo(equipmentCategory2);

        equipmentCategory2.setId(equipmentCategory1.getId());
        assertThat(equipmentCategory1).isEqualTo(equipmentCategory2);

        equipmentCategory2 = getEquipmentCategorySample2();
        assertThat(equipmentCategory1).isNotEqualTo(equipmentCategory2);
    }
}

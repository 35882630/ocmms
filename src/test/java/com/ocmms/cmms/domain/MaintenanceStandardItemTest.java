package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaintenanceStandardItemTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaintenanceStandardItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaintenanceStandardItem.class);
        MaintenanceStandardItem maintenanceStandardItem1 = getMaintenanceStandardItemSample1();
        MaintenanceStandardItem maintenanceStandardItem2 = new MaintenanceStandardItem();
        assertThat(maintenanceStandardItem1).isNotEqualTo(maintenanceStandardItem2);

        maintenanceStandardItem2.setId(maintenanceStandardItem1.getId());
        assertThat(maintenanceStandardItem1).isEqualTo(maintenanceStandardItem2);

        maintenanceStandardItem2 = getMaintenanceStandardItemSample2();
        assertThat(maintenanceStandardItem1).isNotEqualTo(maintenanceStandardItem2);
    }

    @Test
    void standardTest() {
        MaintenanceStandardItem maintenanceStandardItem = getMaintenanceStandardItemRandomSampleGenerator();
        MaintenanceStandard maintenanceStandardBack = getMaintenanceStandardRandomSampleGenerator();

        maintenanceStandardItem.setStandard(maintenanceStandardBack);
        assertThat(maintenanceStandardItem.getStandard()).isEqualTo(maintenanceStandardBack);

        maintenanceStandardItem.standard(null);
        assertThat(maintenanceStandardItem.getStandard()).isNull();
    }
}

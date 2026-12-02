package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaintenanceStandardTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaintenanceStandardTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaintenanceStandard.class);
        MaintenanceStandard maintenanceStandard1 = getMaintenanceStandardSample1();
        MaintenanceStandard maintenanceStandard2 = new MaintenanceStandard();
        assertThat(maintenanceStandard1).isNotEqualTo(maintenanceStandard2);

        maintenanceStandard2.setId(maintenanceStandard1.getId());
        assertThat(maintenanceStandard1).isEqualTo(maintenanceStandard2);

        maintenanceStandard2 = getMaintenanceStandardSample2();
        assertThat(maintenanceStandard1).isNotEqualTo(maintenanceStandard2);
    }
}

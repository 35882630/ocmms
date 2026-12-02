package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaintenanceConditionRuleTestSamples.*;
import static com.ocmms.cmms.domain.MaintenanceStandardTestSamples.*;
import static com.ocmms.cmms.domain.OtTagConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaintenanceConditionRuleTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaintenanceConditionRule.class);
        MaintenanceConditionRule maintenanceConditionRule1 = getMaintenanceConditionRuleSample1();
        MaintenanceConditionRule maintenanceConditionRule2 = new MaintenanceConditionRule();
        assertThat(maintenanceConditionRule1).isNotEqualTo(maintenanceConditionRule2);

        maintenanceConditionRule2.setId(maintenanceConditionRule1.getId());
        assertThat(maintenanceConditionRule1).isEqualTo(maintenanceConditionRule2);

        maintenanceConditionRule2 = getMaintenanceConditionRuleSample2();
        assertThat(maintenanceConditionRule1).isNotEqualTo(maintenanceConditionRule2);
    }

    @Test
    void standardTest() {
        MaintenanceConditionRule maintenanceConditionRule = getMaintenanceConditionRuleRandomSampleGenerator();
        MaintenanceStandard maintenanceStandardBack = getMaintenanceStandardRandomSampleGenerator();

        maintenanceConditionRule.setStandard(maintenanceStandardBack);
        assertThat(maintenanceConditionRule.getStandard()).isEqualTo(maintenanceStandardBack);

        maintenanceConditionRule.standard(null);
        assertThat(maintenanceConditionRule.getStandard()).isNull();
    }

    @Test
    void otTagConfigurationTest() {
        MaintenanceConditionRule maintenanceConditionRule = getMaintenanceConditionRuleRandomSampleGenerator();
        OtTagConfiguration otTagConfigurationBack = getOtTagConfigurationRandomSampleGenerator();

        maintenanceConditionRule.setOtTagConfiguration(otTagConfigurationBack);
        assertThat(maintenanceConditionRule.getOtTagConfiguration()).isEqualTo(otTagConfigurationBack);

        maintenanceConditionRule.otTagConfiguration(null);
        assertThat(maintenanceConditionRule.getOtTagConfiguration()).isNull();
    }
}

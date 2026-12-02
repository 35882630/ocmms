package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AlarmPriorityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AlarmPriorityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AlarmPriority.class);
        AlarmPriority alarmPriority1 = getAlarmPrioritySample1();
        AlarmPriority alarmPriority2 = new AlarmPriority();
        assertThat(alarmPriority1).isNotEqualTo(alarmPriority2);

        alarmPriority2.setId(alarmPriority1.getId());
        assertThat(alarmPriority1).isEqualTo(alarmPriority2);

        alarmPriority2 = getAlarmPrioritySample2();
        assertThat(alarmPriority1).isNotEqualTo(alarmPriority2);
    }
}

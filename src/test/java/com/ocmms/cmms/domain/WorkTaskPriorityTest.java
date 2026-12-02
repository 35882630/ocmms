package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.WorkTaskPriorityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkTaskPriorityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkTaskPriority.class);
        WorkTaskPriority workTaskPriority1 = getWorkTaskPrioritySample1();
        WorkTaskPriority workTaskPriority2 = new WorkTaskPriority();
        assertThat(workTaskPriority1).isNotEqualTo(workTaskPriority2);

        workTaskPriority2.setId(workTaskPriority1.getId());
        assertThat(workTaskPriority1).isEqualTo(workTaskPriority2);

        workTaskPriority2 = getWorkTaskPrioritySample2();
        assertThat(workTaskPriority1).isNotEqualTo(workTaskPriority2);
    }
}

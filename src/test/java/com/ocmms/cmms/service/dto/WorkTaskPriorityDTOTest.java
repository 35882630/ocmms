package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkTaskPriorityDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkTaskPriorityDTO.class);
        WorkTaskPriorityDTO workTaskPriorityDTO1 = new WorkTaskPriorityDTO();
        workTaskPriorityDTO1.setId(1L);
        WorkTaskPriorityDTO workTaskPriorityDTO2 = new WorkTaskPriorityDTO();
        assertThat(workTaskPriorityDTO1).isNotEqualTo(workTaskPriorityDTO2);
        workTaskPriorityDTO2.setId(workTaskPriorityDTO1.getId());
        assertThat(workTaskPriorityDTO1).isEqualTo(workTaskPriorityDTO2);
        workTaskPriorityDTO2.setId(2L);
        assertThat(workTaskPriorityDTO1).isNotEqualTo(workTaskPriorityDTO2);
        workTaskPriorityDTO1.setId(null);
        assertThat(workTaskPriorityDTO1).isNotEqualTo(workTaskPriorityDTO2);
    }
}

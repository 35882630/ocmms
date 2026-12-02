package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkTaskDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkTaskDTO.class);
        WorkTaskDTO workTaskDTO1 = new WorkTaskDTO();
        workTaskDTO1.setId(1L);
        WorkTaskDTO workTaskDTO2 = new WorkTaskDTO();
        assertThat(workTaskDTO1).isNotEqualTo(workTaskDTO2);
        workTaskDTO2.setId(workTaskDTO1.getId());
        assertThat(workTaskDTO1).isEqualTo(workTaskDTO2);
        workTaskDTO2.setId(2L);
        assertThat(workTaskDTO1).isNotEqualTo(workTaskDTO2);
        workTaskDTO1.setId(null);
        assertThat(workTaskDTO1).isNotEqualTo(workTaskDTO2);
    }
}

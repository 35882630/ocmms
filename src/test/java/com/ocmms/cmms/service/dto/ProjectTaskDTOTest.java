package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectTaskDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectTaskDTO.class);
        ProjectTaskDTO projectTaskDTO1 = new ProjectTaskDTO();
        projectTaskDTO1.setId(1L);
        ProjectTaskDTO projectTaskDTO2 = new ProjectTaskDTO();
        assertThat(projectTaskDTO1).isNotEqualTo(projectTaskDTO2);
        projectTaskDTO2.setId(projectTaskDTO1.getId());
        assertThat(projectTaskDTO1).isEqualTo(projectTaskDTO2);
        projectTaskDTO2.setId(2L);
        assertThat(projectTaskDTO1).isNotEqualTo(projectTaskDTO2);
        projectTaskDTO1.setId(null);
        assertThat(projectTaskDTO1).isNotEqualTo(projectTaskDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectPlanDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectPlanDTO.class);
        ProjectPlanDTO projectPlanDTO1 = new ProjectPlanDTO();
        projectPlanDTO1.setId(1L);
        ProjectPlanDTO projectPlanDTO2 = new ProjectPlanDTO();
        assertThat(projectPlanDTO1).isNotEqualTo(projectPlanDTO2);
        projectPlanDTO2.setId(projectPlanDTO1.getId());
        assertThat(projectPlanDTO1).isEqualTo(projectPlanDTO2);
        projectPlanDTO2.setId(2L);
        assertThat(projectPlanDTO1).isNotEqualTo(projectPlanDTO2);
        projectPlanDTO1.setId(null);
        assertThat(projectPlanDTO1).isNotEqualTo(projectPlanDTO2);
    }
}

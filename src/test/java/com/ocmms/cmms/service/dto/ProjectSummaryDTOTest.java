package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectSummaryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectSummaryDTO.class);
        ProjectSummaryDTO projectSummaryDTO1 = new ProjectSummaryDTO();
        projectSummaryDTO1.setId(1L);
        ProjectSummaryDTO projectSummaryDTO2 = new ProjectSummaryDTO();
        assertThat(projectSummaryDTO1).isNotEqualTo(projectSummaryDTO2);
        projectSummaryDTO2.setId(projectSummaryDTO1.getId());
        assertThat(projectSummaryDTO1).isEqualTo(projectSummaryDTO2);
        projectSummaryDTO2.setId(2L);
        assertThat(projectSummaryDTO1).isNotEqualTo(projectSummaryDTO2);
        projectSummaryDTO1.setId(null);
        assertThat(projectSummaryDTO1).isNotEqualTo(projectSummaryDTO2);
    }
}

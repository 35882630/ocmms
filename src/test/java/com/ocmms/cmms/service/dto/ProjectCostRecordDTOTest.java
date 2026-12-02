package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectCostRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectCostRecordDTO.class);
        ProjectCostRecordDTO projectCostRecordDTO1 = new ProjectCostRecordDTO();
        projectCostRecordDTO1.setId(1L);
        ProjectCostRecordDTO projectCostRecordDTO2 = new ProjectCostRecordDTO();
        assertThat(projectCostRecordDTO1).isNotEqualTo(projectCostRecordDTO2);
        projectCostRecordDTO2.setId(projectCostRecordDTO1.getId());
        assertThat(projectCostRecordDTO1).isEqualTo(projectCostRecordDTO2);
        projectCostRecordDTO2.setId(2L);
        assertThat(projectCostRecordDTO1).isNotEqualTo(projectCostRecordDTO2);
        projectCostRecordDTO1.setId(null);
        assertThat(projectCostRecordDTO1).isNotEqualTo(projectCostRecordDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectExecutionRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectExecutionRecordDTO.class);
        ProjectExecutionRecordDTO projectExecutionRecordDTO1 = new ProjectExecutionRecordDTO();
        projectExecutionRecordDTO1.setId(1L);
        ProjectExecutionRecordDTO projectExecutionRecordDTO2 = new ProjectExecutionRecordDTO();
        assertThat(projectExecutionRecordDTO1).isNotEqualTo(projectExecutionRecordDTO2);
        projectExecutionRecordDTO2.setId(projectExecutionRecordDTO1.getId());
        assertThat(projectExecutionRecordDTO1).isEqualTo(projectExecutionRecordDTO2);
        projectExecutionRecordDTO2.setId(2L);
        assertThat(projectExecutionRecordDTO1).isNotEqualTo(projectExecutionRecordDTO2);
        projectExecutionRecordDTO1.setId(null);
        assertThat(projectExecutionRecordDTO1).isNotEqualTo(projectExecutionRecordDTO2);
    }
}

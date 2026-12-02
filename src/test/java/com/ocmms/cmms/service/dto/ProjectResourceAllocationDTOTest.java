package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectResourceAllocationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectResourceAllocationDTO.class);
        ProjectResourceAllocationDTO projectResourceAllocationDTO1 = new ProjectResourceAllocationDTO();
        projectResourceAllocationDTO1.setId(1L);
        ProjectResourceAllocationDTO projectResourceAllocationDTO2 = new ProjectResourceAllocationDTO();
        assertThat(projectResourceAllocationDTO1).isNotEqualTo(projectResourceAllocationDTO2);
        projectResourceAllocationDTO2.setId(projectResourceAllocationDTO1.getId());
        assertThat(projectResourceAllocationDTO1).isEqualTo(projectResourceAllocationDTO2);
        projectResourceAllocationDTO2.setId(2L);
        assertThat(projectResourceAllocationDTO1).isNotEqualTo(projectResourceAllocationDTO2);
        projectResourceAllocationDTO1.setId(null);
        assertThat(projectResourceAllocationDTO1).isNotEqualTo(projectResourceAllocationDTO2);
    }
}

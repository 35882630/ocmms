package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkTaskCategoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkTaskCategoryDTO.class);
        WorkTaskCategoryDTO workTaskCategoryDTO1 = new WorkTaskCategoryDTO();
        workTaskCategoryDTO1.setId(1L);
        WorkTaskCategoryDTO workTaskCategoryDTO2 = new WorkTaskCategoryDTO();
        assertThat(workTaskCategoryDTO1).isNotEqualTo(workTaskCategoryDTO2);
        workTaskCategoryDTO2.setId(workTaskCategoryDTO1.getId());
        assertThat(workTaskCategoryDTO1).isEqualTo(workTaskCategoryDTO2);
        workTaskCategoryDTO2.setId(2L);
        assertThat(workTaskCategoryDTO1).isNotEqualTo(workTaskCategoryDTO2);
        workTaskCategoryDTO1.setId(null);
        assertThat(workTaskCategoryDTO1).isNotEqualTo(workTaskCategoryDTO2);
    }
}

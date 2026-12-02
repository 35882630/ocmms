package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcessOrderDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcessOrderDTO.class);
        ProcessOrderDTO processOrderDTO1 = new ProcessOrderDTO();
        processOrderDTO1.setId(1L);
        ProcessOrderDTO processOrderDTO2 = new ProcessOrderDTO();
        assertThat(processOrderDTO1).isNotEqualTo(processOrderDTO2);
        processOrderDTO2.setId(processOrderDTO1.getId());
        assertThat(processOrderDTO1).isEqualTo(processOrderDTO2);
        processOrderDTO2.setId(2L);
        assertThat(processOrderDTO1).isNotEqualTo(processOrderDTO2);
        processOrderDTO1.setId(null);
        assertThat(processOrderDTO1).isNotEqualTo(processOrderDTO2);
    }
}

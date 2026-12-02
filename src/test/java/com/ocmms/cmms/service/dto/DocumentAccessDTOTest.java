package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentAccessDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentAccessDTO.class);
        DocumentAccessDTO documentAccessDTO1 = new DocumentAccessDTO();
        documentAccessDTO1.setId(1L);
        DocumentAccessDTO documentAccessDTO2 = new DocumentAccessDTO();
        assertThat(documentAccessDTO1).isNotEqualTo(documentAccessDTO2);
        documentAccessDTO2.setId(documentAccessDTO1.getId());
        assertThat(documentAccessDTO1).isEqualTo(documentAccessDTO2);
        documentAccessDTO2.setId(2L);
        assertThat(documentAccessDTO1).isNotEqualTo(documentAccessDTO2);
        documentAccessDTO1.setId(null);
        assertThat(documentAccessDTO1).isNotEqualTo(documentAccessDTO2);
    }
}

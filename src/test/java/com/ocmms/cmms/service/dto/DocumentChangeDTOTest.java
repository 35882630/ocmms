package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentChangeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentChangeDTO.class);
        DocumentChangeDTO documentChangeDTO1 = new DocumentChangeDTO();
        documentChangeDTO1.setId(1L);
        DocumentChangeDTO documentChangeDTO2 = new DocumentChangeDTO();
        assertThat(documentChangeDTO1).isNotEqualTo(documentChangeDTO2);
        documentChangeDTO2.setId(documentChangeDTO1.getId());
        assertThat(documentChangeDTO1).isEqualTo(documentChangeDTO2);
        documentChangeDTO2.setId(2L);
        assertThat(documentChangeDTO1).isNotEqualTo(documentChangeDTO2);
        documentChangeDTO1.setId(null);
        assertThat(documentChangeDTO1).isNotEqualTo(documentChangeDTO2);
    }
}

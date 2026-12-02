package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class QualityIssueDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(QualityIssueDTO.class);
        QualityIssueDTO qualityIssueDTO1 = new QualityIssueDTO();
        qualityIssueDTO1.setId(1L);
        QualityIssueDTO qualityIssueDTO2 = new QualityIssueDTO();
        assertThat(qualityIssueDTO1).isNotEqualTo(qualityIssueDTO2);
        qualityIssueDTO2.setId(qualityIssueDTO1.getId());
        assertThat(qualityIssueDTO1).isEqualTo(qualityIssueDTO2);
        qualityIssueDTO2.setId(2L);
        assertThat(qualityIssueDTO1).isNotEqualTo(qualityIssueDTO2);
        qualityIssueDTO1.setId(null);
        assertThat(qualityIssueDTO1).isNotEqualTo(qualityIssueDTO2);
    }
}

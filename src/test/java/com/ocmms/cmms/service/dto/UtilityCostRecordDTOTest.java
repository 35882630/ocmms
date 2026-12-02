package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UtilityCostRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(UtilityCostRecordDTO.class);
        UtilityCostRecordDTO utilityCostRecordDTO1 = new UtilityCostRecordDTO();
        utilityCostRecordDTO1.setId(1L);
        UtilityCostRecordDTO utilityCostRecordDTO2 = new UtilityCostRecordDTO();
        assertThat(utilityCostRecordDTO1).isNotEqualTo(utilityCostRecordDTO2);
        utilityCostRecordDTO2.setId(utilityCostRecordDTO1.getId());
        assertThat(utilityCostRecordDTO1).isEqualTo(utilityCostRecordDTO2);
        utilityCostRecordDTO2.setId(2L);
        assertThat(utilityCostRecordDTO1).isNotEqualTo(utilityCostRecordDTO2);
        utilityCostRecordDTO1.setId(null);
        assertThat(utilityCostRecordDTO1).isNotEqualTo(utilityCostRecordDTO2);
    }
}

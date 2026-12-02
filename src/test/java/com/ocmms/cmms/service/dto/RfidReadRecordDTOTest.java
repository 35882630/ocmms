package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RfidReadRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RfidReadRecordDTO.class);
        RfidReadRecordDTO rfidReadRecordDTO1 = new RfidReadRecordDTO();
        rfidReadRecordDTO1.setId(1L);
        RfidReadRecordDTO rfidReadRecordDTO2 = new RfidReadRecordDTO();
        assertThat(rfidReadRecordDTO1).isNotEqualTo(rfidReadRecordDTO2);
        rfidReadRecordDTO2.setId(rfidReadRecordDTO1.getId());
        assertThat(rfidReadRecordDTO1).isEqualTo(rfidReadRecordDTO2);
        rfidReadRecordDTO2.setId(2L);
        assertThat(rfidReadRecordDTO1).isNotEqualTo(rfidReadRecordDTO2);
        rfidReadRecordDTO1.setId(null);
        assertThat(rfidReadRecordDTO1).isNotEqualTo(rfidReadRecordDTO2);
    }
}

package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RfidTagDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RfidTagDTO.class);
        RfidTagDTO rfidTagDTO1 = new RfidTagDTO();
        rfidTagDTO1.setId(1L);
        RfidTagDTO rfidTagDTO2 = new RfidTagDTO();
        assertThat(rfidTagDTO1).isNotEqualTo(rfidTagDTO2);
        rfidTagDTO2.setId(rfidTagDTO1.getId());
        assertThat(rfidTagDTO1).isEqualTo(rfidTagDTO2);
        rfidTagDTO2.setId(2L);
        assertThat(rfidTagDTO1).isNotEqualTo(rfidTagDTO2);
        rfidTagDTO1.setId(null);
        assertThat(rfidTagDTO1).isNotEqualTo(rfidTagDTO2);
    }
}

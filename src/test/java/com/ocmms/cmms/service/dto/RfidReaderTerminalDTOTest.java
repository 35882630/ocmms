package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RfidReaderTerminalDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RfidReaderTerminalDTO.class);
        RfidReaderTerminalDTO rfidReaderTerminalDTO1 = new RfidReaderTerminalDTO();
        rfidReaderTerminalDTO1.setId(1L);
        RfidReaderTerminalDTO rfidReaderTerminalDTO2 = new RfidReaderTerminalDTO();
        assertThat(rfidReaderTerminalDTO1).isNotEqualTo(rfidReaderTerminalDTO2);
        rfidReaderTerminalDTO2.setId(rfidReaderTerminalDTO1.getId());
        assertThat(rfidReaderTerminalDTO1).isEqualTo(rfidReaderTerminalDTO2);
        rfidReaderTerminalDTO2.setId(2L);
        assertThat(rfidReaderTerminalDTO1).isNotEqualTo(rfidReaderTerminalDTO2);
        rfidReaderTerminalDTO1.setId(null);
        assertThat(rfidReaderTerminalDTO1).isNotEqualTo(rfidReaderTerminalDTO2);
    }
}

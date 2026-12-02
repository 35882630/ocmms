package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CustomerVoiceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CustomerVoiceDTO.class);
        CustomerVoiceDTO customerVoiceDTO1 = new CustomerVoiceDTO();
        customerVoiceDTO1.setId(1L);
        CustomerVoiceDTO customerVoiceDTO2 = new CustomerVoiceDTO();
        assertThat(customerVoiceDTO1).isNotEqualTo(customerVoiceDTO2);
        customerVoiceDTO2.setId(customerVoiceDTO1.getId());
        assertThat(customerVoiceDTO1).isEqualTo(customerVoiceDTO2);
        customerVoiceDTO2.setId(2L);
        assertThat(customerVoiceDTO1).isNotEqualTo(customerVoiceDTO2);
        customerVoiceDTO1.setId(null);
        assertThat(customerVoiceDTO1).isNotEqualTo(customerVoiceDTO2);
    }
}

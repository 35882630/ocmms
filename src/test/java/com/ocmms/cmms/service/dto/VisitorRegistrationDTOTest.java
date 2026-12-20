package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VisitorRegistrationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(VisitorRegistrationDTO.class);
        VisitorRegistrationDTO visitorRegistrationDTO1 = new VisitorRegistrationDTO();
        visitorRegistrationDTO1.setId(1L);
        VisitorRegistrationDTO visitorRegistrationDTO2 = new VisitorRegistrationDTO();
        assertThat(visitorRegistrationDTO1).isNotEqualTo(visitorRegistrationDTO2);
        visitorRegistrationDTO2.setId(visitorRegistrationDTO1.getId());
        assertThat(visitorRegistrationDTO1).isEqualTo(visitorRegistrationDTO2);
        visitorRegistrationDTO2.setId(2L);
        assertThat(visitorRegistrationDTO1).isNotEqualTo(visitorRegistrationDTO2);
        visitorRegistrationDTO1.setId(null);
        assertThat(visitorRegistrationDTO1).isNotEqualTo(visitorRegistrationDTO2);
    }
}

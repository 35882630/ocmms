package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AccessControlDoorDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AccessControlDoorDTO.class);
        AccessControlDoorDTO accessControlDoorDTO1 = new AccessControlDoorDTO();
        accessControlDoorDTO1.setId(1L);
        AccessControlDoorDTO accessControlDoorDTO2 = new AccessControlDoorDTO();
        assertThat(accessControlDoorDTO1).isNotEqualTo(accessControlDoorDTO2);
        accessControlDoorDTO2.setId(accessControlDoorDTO1.getId());
        assertThat(accessControlDoorDTO1).isEqualTo(accessControlDoorDTO2);
        accessControlDoorDTO2.setId(2L);
        assertThat(accessControlDoorDTO1).isNotEqualTo(accessControlDoorDTO2);
        accessControlDoorDTO1.setId(null);
        assertThat(accessControlDoorDTO1).isNotEqualTo(accessControlDoorDTO2);
    }
}

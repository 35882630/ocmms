package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AccessMemberDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AccessMemberDTO.class);
        AccessMemberDTO accessMemberDTO1 = new AccessMemberDTO();
        accessMemberDTO1.setId(1L);
        AccessMemberDTO accessMemberDTO2 = new AccessMemberDTO();
        assertThat(accessMemberDTO1).isNotEqualTo(accessMemberDTO2);
        accessMemberDTO2.setId(accessMemberDTO1.getId());
        assertThat(accessMemberDTO1).isEqualTo(accessMemberDTO2);
        accessMemberDTO2.setId(2L);
        assertThat(accessMemberDTO1).isNotEqualTo(accessMemberDTO2);
        accessMemberDTO1.setId(null);
        assertThat(accessMemberDTO1).isNotEqualTo(accessMemberDTO2);
    }
}

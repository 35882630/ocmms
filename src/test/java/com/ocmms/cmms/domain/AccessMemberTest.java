package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AccessMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AccessMemberTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AccessMember.class);
        AccessMember accessMember1 = getAccessMemberSample1();
        AccessMember accessMember2 = new AccessMember();
        assertThat(accessMember1).isNotEqualTo(accessMember2);

        accessMember2.setId(accessMember1.getId());
        assertThat(accessMember1).isEqualTo(accessMember2);

        accessMember2 = getAccessMemberSample2();
        assertThat(accessMember1).isNotEqualTo(accessMember2);
    }
}

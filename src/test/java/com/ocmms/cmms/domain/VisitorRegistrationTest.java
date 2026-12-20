package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AccessMemberTestSamples.*;
import static com.ocmms.cmms.domain.VisitorRegistrationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VisitorRegistrationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(VisitorRegistration.class);
        VisitorRegistration visitorRegistration1 = getVisitorRegistrationSample1();
        VisitorRegistration visitorRegistration2 = new VisitorRegistration();
        assertThat(visitorRegistration1).isNotEqualTo(visitorRegistration2);

        visitorRegistration2.setId(visitorRegistration1.getId());
        assertThat(visitorRegistration1).isEqualTo(visitorRegistration2);

        visitorRegistration2 = getVisitorRegistrationSample2();
        assertThat(visitorRegistration1).isNotEqualTo(visitorRegistration2);
    }

    @Test
    void baggeNumberTest() {
        VisitorRegistration visitorRegistration = getVisitorRegistrationRandomSampleGenerator();
        AccessMember accessMemberBack = getAccessMemberRandomSampleGenerator();

        visitorRegistration.setBaggeNumber(accessMemberBack);
        assertThat(visitorRegistration.getBaggeNumber()).isEqualTo(accessMemberBack);

        visitorRegistration.baggeNumber(null);
        assertThat(visitorRegistration.getBaggeNumber()).isNull();
    }

    @Test
    void hostTest() {
        VisitorRegistration visitorRegistration = getVisitorRegistrationRandomSampleGenerator();
        AccessMember accessMemberBack = getAccessMemberRandomSampleGenerator();

        visitorRegistration.setHost(accessMemberBack);
        assertThat(visitorRegistration.getHost()).isEqualTo(accessMemberBack);

        visitorRegistration.host(null);
        assertThat(visitorRegistration.getHost()).isNull();
    }
}

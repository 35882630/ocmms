package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AccessControlDoorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AccessControlDoorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AccessControlDoor.class);
        AccessControlDoor accessControlDoor1 = getAccessControlDoorSample1();
        AccessControlDoor accessControlDoor2 = new AccessControlDoor();
        assertThat(accessControlDoor1).isNotEqualTo(accessControlDoor2);

        accessControlDoor2.setId(accessControlDoor1.getId());
        assertThat(accessControlDoor1).isEqualTo(accessControlDoor2);

        accessControlDoor2 = getAccessControlDoorSample2();
        assertThat(accessControlDoor1).isNotEqualTo(accessControlDoor2);
    }
}

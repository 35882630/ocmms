package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DoorAccessEventTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DoorAccessEventTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DoorAccessEvent.class);
        DoorAccessEvent doorAccessEvent1 = getDoorAccessEventSample1();
        DoorAccessEvent doorAccessEvent2 = new DoorAccessEvent();
        assertThat(doorAccessEvent1).isNotEqualTo(doorAccessEvent2);

        doorAccessEvent2.setId(doorAccessEvent1.getId());
        assertThat(doorAccessEvent1).isEqualTo(doorAccessEvent2);

        doorAccessEvent2 = getDoorAccessEventSample2();
        assertThat(doorAccessEvent1).isNotEqualTo(doorAccessEvent2);
    }
}

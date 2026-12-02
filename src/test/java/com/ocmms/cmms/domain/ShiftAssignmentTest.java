package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProductionShiftScheduleTestSamples.*;
import static com.ocmms.cmms.domain.ShiftAssignmentTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ShiftAssignmentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ShiftAssignment.class);
        ShiftAssignment shiftAssignment1 = getShiftAssignmentSample1();
        ShiftAssignment shiftAssignment2 = new ShiftAssignment();
        assertThat(shiftAssignment1).isNotEqualTo(shiftAssignment2);

        shiftAssignment2.setId(shiftAssignment1.getId());
        assertThat(shiftAssignment1).isEqualTo(shiftAssignment2);

        shiftAssignment2 = getShiftAssignmentSample2();
        assertThat(shiftAssignment1).isNotEqualTo(shiftAssignment2);
    }

    @Test
    void scheduleTest() {
        ShiftAssignment shiftAssignment = getShiftAssignmentRandomSampleGenerator();
        ProductionShiftSchedule productionShiftScheduleBack = getProductionShiftScheduleRandomSampleGenerator();

        shiftAssignment.setSchedule(productionShiftScheduleBack);
        assertThat(shiftAssignment.getSchedule()).isEqualTo(productionShiftScheduleBack);

        shiftAssignment.schedule(null);
        assertThat(shiftAssignment.getSchedule()).isNull();
    }

    @Test
    void memberTest() {
        ShiftAssignment shiftAssignment = getShiftAssignmentRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        shiftAssignment.setMember(organizationMemberBack);
        assertThat(shiftAssignment.getMember()).isEqualTo(organizationMemberBack);

        shiftAssignment.member(null);
        assertThat(shiftAssignment.getMember()).isNull();
    }
}

package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AttendanceRecordTestSamples.*;
import static com.ocmms.cmms.domain.LeaveRequestTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.RfidReadRecordTestSamples.*;
import static com.ocmms.cmms.domain.ShiftAssignmentTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AttendanceRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AttendanceRecord.class);
        AttendanceRecord attendanceRecord1 = getAttendanceRecordSample1();
        AttendanceRecord attendanceRecord2 = new AttendanceRecord();
        assertThat(attendanceRecord1).isNotEqualTo(attendanceRecord2);

        attendanceRecord2.setId(attendanceRecord1.getId());
        assertThat(attendanceRecord1).isEqualTo(attendanceRecord2);

        attendanceRecord2 = getAttendanceRecordSample2();
        assertThat(attendanceRecord1).isNotEqualTo(attendanceRecord2);
    }

    @Test
    void memberTest() {
        AttendanceRecord attendanceRecord = getAttendanceRecordRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        attendanceRecord.setMember(organizationMemberBack);
        assertThat(attendanceRecord.getMember()).isEqualTo(organizationMemberBack);

        attendanceRecord.member(null);
        assertThat(attendanceRecord.getMember()).isNull();
    }

    @Test
    void shiftAssignmentTest() {
        AttendanceRecord attendanceRecord = getAttendanceRecordRandomSampleGenerator();
        ShiftAssignment shiftAssignmentBack = getShiftAssignmentRandomSampleGenerator();

        attendanceRecord.setShiftAssignment(shiftAssignmentBack);
        assertThat(attendanceRecord.getShiftAssignment()).isEqualTo(shiftAssignmentBack);

        attendanceRecord.shiftAssignment(null);
        assertThat(attendanceRecord.getShiftAssignment()).isNull();
    }

    @Test
    void leaveRequestTest() {
        AttendanceRecord attendanceRecord = getAttendanceRecordRandomSampleGenerator();
        LeaveRequest leaveRequestBack = getLeaveRequestRandomSampleGenerator();

        attendanceRecord.setLeaveRequest(leaveRequestBack);
        assertThat(attendanceRecord.getLeaveRequest()).isEqualTo(leaveRequestBack);

        attendanceRecord.leaveRequest(null);
        assertThat(attendanceRecord.getLeaveRequest()).isNull();
    }

    @Test
    void checkInReadTest() {
        AttendanceRecord attendanceRecord = getAttendanceRecordRandomSampleGenerator();
        RfidReadRecord rfidReadRecordBack = getRfidReadRecordRandomSampleGenerator();

        attendanceRecord.setCheckInRead(rfidReadRecordBack);
        assertThat(attendanceRecord.getCheckInRead()).isEqualTo(rfidReadRecordBack);

        attendanceRecord.checkInRead(null);
        assertThat(attendanceRecord.getCheckInRead()).isNull();
    }

    @Test
    void checkOutReadTest() {
        AttendanceRecord attendanceRecord = getAttendanceRecordRandomSampleGenerator();
        RfidReadRecord rfidReadRecordBack = getRfidReadRecordRandomSampleGenerator();

        attendanceRecord.setCheckOutRead(rfidReadRecordBack);
        assertThat(attendanceRecord.getCheckOutRead()).isEqualTo(rfidReadRecordBack);

        attendanceRecord.checkOutRead(null);
        assertThat(attendanceRecord.getCheckOutRead()).isNull();
    }
}

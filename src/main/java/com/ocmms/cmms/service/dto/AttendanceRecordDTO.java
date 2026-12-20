package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.AttendanceSource;
import com.ocmms.cmms.domain.enumeration.AttendanceStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.AttendanceRecord} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AttendanceRecordDTO implements Serializable {

    private Long id;

    @NotNull
    private String recordCode;

    @NotNull
    private LocalDate workDate;

    private ZonedDateTime checkInAt;

    private ZonedDateTime checkOutAt;

    private Integer breakMinutes;

    private Integer workedMinutes;

    private Integer overtimeMinutes;

    private Integer lateMinutes;

    private Integer earlyLeaveMinutes;

    @NotNull
    private AttendanceStatus status;

    @NotNull
    private AttendanceSource source;

    private String correctionReason;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private OrganizationMemberDTO member;

    private ShiftAssignmentDTO shiftAssignment;

    private LeaveRequestDTO leaveRequest;

    private RfidReadRecordDTO checkInRead;

    private RfidReadRecordDTO checkOutRead;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordCode() {
        return recordCode;
    }

    public void setRecordCode(String recordCode) {
        this.recordCode = recordCode;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public ZonedDateTime getCheckInAt() {
        return checkInAt;
    }

    public void setCheckInAt(ZonedDateTime checkInAt) {
        this.checkInAt = checkInAt;
    }

    public ZonedDateTime getCheckOutAt() {
        return checkOutAt;
    }

    public void setCheckOutAt(ZonedDateTime checkOutAt) {
        this.checkOutAt = checkOutAt;
    }

    public Integer getBreakMinutes() {
        return breakMinutes;
    }

    public void setBreakMinutes(Integer breakMinutes) {
        this.breakMinutes = breakMinutes;
    }

    public Integer getWorkedMinutes() {
        return workedMinutes;
    }

    public void setWorkedMinutes(Integer workedMinutes) {
        this.workedMinutes = workedMinutes;
    }

    public Integer getOvertimeMinutes() {
        return overtimeMinutes;
    }

    public void setOvertimeMinutes(Integer overtimeMinutes) {
        this.overtimeMinutes = overtimeMinutes;
    }

    public Integer getLateMinutes() {
        return lateMinutes;
    }

    public void setLateMinutes(Integer lateMinutes) {
        this.lateMinutes = lateMinutes;
    }

    public Integer getEarlyLeaveMinutes() {
        return earlyLeaveMinutes;
    }

    public void setEarlyLeaveMinutes(Integer earlyLeaveMinutes) {
        this.earlyLeaveMinutes = earlyLeaveMinutes;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public AttendanceSource getSource() {
        return source;
    }

    public void setSource(AttendanceSource source) {
        this.source = source;
    }

    public String getCorrectionReason() {
        return correctionReason;
    }

    public void setCorrectionReason(String correctionReason) {
        this.correctionReason = correctionReason;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    public ShiftAssignmentDTO getShiftAssignment() {
        return shiftAssignment;
    }

    public void setShiftAssignment(ShiftAssignmentDTO shiftAssignment) {
        this.shiftAssignment = shiftAssignment;
    }

    public LeaveRequestDTO getLeaveRequest() {
        return leaveRequest;
    }

    public void setLeaveRequest(LeaveRequestDTO leaveRequest) {
        this.leaveRequest = leaveRequest;
    }

    public RfidReadRecordDTO getCheckInRead() {
        return checkInRead;
    }

    public void setCheckInRead(RfidReadRecordDTO checkInRead) {
        this.checkInRead = checkInRead;
    }

    public RfidReadRecordDTO getCheckOutRead() {
        return checkOutRead;
    }

    public void setCheckOutRead(RfidReadRecordDTO checkOutRead) {
        this.checkOutRead = checkOutRead;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AttendanceRecordDTO)) {
            return false;
        }

        AttendanceRecordDTO attendanceRecordDTO = (AttendanceRecordDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, attendanceRecordDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AttendanceRecordDTO{" +
            "id=" + getId() +
            ", recordCode='" + getRecordCode() + "'" +
            ", workDate='" + getWorkDate() + "'" +
            ", checkInAt='" + getCheckInAt() + "'" +
            ", checkOutAt='" + getCheckOutAt() + "'" +
            ", breakMinutes=" + getBreakMinutes() +
            ", workedMinutes=" + getWorkedMinutes() +
            ", overtimeMinutes=" + getOvertimeMinutes() +
            ", lateMinutes=" + getLateMinutes() +
            ", earlyLeaveMinutes=" + getEarlyLeaveMinutes() +
            ", status='" + getStatus() + "'" +
            ", source='" + getSource() + "'" +
            ", correctionReason='" + getCorrectionReason() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", member=" + getMember() +
            ", shiftAssignment=" + getShiftAssignment() +
            ", leaveRequest=" + getLeaveRequest() +
            ", checkInRead=" + getCheckInRead() +
            ", checkOutRead=" + getCheckOutRead() +
            "}";
    }
}

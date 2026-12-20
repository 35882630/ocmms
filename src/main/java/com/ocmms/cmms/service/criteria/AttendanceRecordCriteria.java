package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.AttendanceSource;
import com.ocmms.cmms.domain.enumeration.AttendanceStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.AttendanceRecord} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.AttendanceRecordResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /attendance-records?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AttendanceRecordCriteria implements Serializable, Criteria {

    /**
     * Class for filtering AttendanceStatus
     */
    public static class AttendanceStatusFilter extends Filter<AttendanceStatus> {

        public AttendanceStatusFilter() {}

        public AttendanceStatusFilter(AttendanceStatusFilter filter) {
            super(filter);
        }

        @Override
        public AttendanceStatusFilter copy() {
            return new AttendanceStatusFilter(this);
        }
    }

    /**
     * Class for filtering AttendanceSource
     */
    public static class AttendanceSourceFilter extends Filter<AttendanceSource> {

        public AttendanceSourceFilter() {}

        public AttendanceSourceFilter(AttendanceSourceFilter filter) {
            super(filter);
        }

        @Override
        public AttendanceSourceFilter copy() {
            return new AttendanceSourceFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter recordCode;

    private LocalDateFilter workDate;

    private ZonedDateTimeFilter checkInAt;

    private ZonedDateTimeFilter checkOutAt;

    private IntegerFilter breakMinutes;

    private IntegerFilter workedMinutes;

    private IntegerFilter overtimeMinutes;

    private IntegerFilter lateMinutes;

    private IntegerFilter earlyLeaveMinutes;

    private AttendanceStatusFilter status;

    private AttendanceSourceFilter source;

    private StringFilter correctionReason;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter memberId;

    private LongFilter shiftAssignmentId;

    private LongFilter leaveRequestId;

    private LongFilter checkInReadId;

    private LongFilter checkOutReadId;

    private Boolean distinct;

    public AttendanceRecordCriteria() {}

    public AttendanceRecordCriteria(AttendanceRecordCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.recordCode = other.optionalRecordCode().map(StringFilter::copy).orElse(null);
        this.workDate = other.optionalWorkDate().map(LocalDateFilter::copy).orElse(null);
        this.checkInAt = other.optionalCheckInAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.checkOutAt = other.optionalCheckOutAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.breakMinutes = other.optionalBreakMinutes().map(IntegerFilter::copy).orElse(null);
        this.workedMinutes = other.optionalWorkedMinutes().map(IntegerFilter::copy).orElse(null);
        this.overtimeMinutes = other.optionalOvertimeMinutes().map(IntegerFilter::copy).orElse(null);
        this.lateMinutes = other.optionalLateMinutes().map(IntegerFilter::copy).orElse(null);
        this.earlyLeaveMinutes = other.optionalEarlyLeaveMinutes().map(IntegerFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(AttendanceStatusFilter::copy).orElse(null);
        this.source = other.optionalSource().map(AttendanceSourceFilter::copy).orElse(null);
        this.correctionReason = other.optionalCorrectionReason().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.memberId = other.optionalMemberId().map(LongFilter::copy).orElse(null);
        this.shiftAssignmentId = other.optionalShiftAssignmentId().map(LongFilter::copy).orElse(null);
        this.leaveRequestId = other.optionalLeaveRequestId().map(LongFilter::copy).orElse(null);
        this.checkInReadId = other.optionalCheckInReadId().map(LongFilter::copy).orElse(null);
        this.checkOutReadId = other.optionalCheckOutReadId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AttendanceRecordCriteria copy() {
        return new AttendanceRecordCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getRecordCode() {
        return recordCode;
    }

    public Optional<StringFilter> optionalRecordCode() {
        return Optional.ofNullable(recordCode);
    }

    public StringFilter recordCode() {
        if (recordCode == null) {
            setRecordCode(new StringFilter());
        }
        return recordCode;
    }

    public void setRecordCode(StringFilter recordCode) {
        this.recordCode = recordCode;
    }

    public LocalDateFilter getWorkDate() {
        return workDate;
    }

    public Optional<LocalDateFilter> optionalWorkDate() {
        return Optional.ofNullable(workDate);
    }

    public LocalDateFilter workDate() {
        if (workDate == null) {
            setWorkDate(new LocalDateFilter());
        }
        return workDate;
    }

    public void setWorkDate(LocalDateFilter workDate) {
        this.workDate = workDate;
    }

    public ZonedDateTimeFilter getCheckInAt() {
        return checkInAt;
    }

    public Optional<ZonedDateTimeFilter> optionalCheckInAt() {
        return Optional.ofNullable(checkInAt);
    }

    public ZonedDateTimeFilter checkInAt() {
        if (checkInAt == null) {
            setCheckInAt(new ZonedDateTimeFilter());
        }
        return checkInAt;
    }

    public void setCheckInAt(ZonedDateTimeFilter checkInAt) {
        this.checkInAt = checkInAt;
    }

    public ZonedDateTimeFilter getCheckOutAt() {
        return checkOutAt;
    }

    public Optional<ZonedDateTimeFilter> optionalCheckOutAt() {
        return Optional.ofNullable(checkOutAt);
    }

    public ZonedDateTimeFilter checkOutAt() {
        if (checkOutAt == null) {
            setCheckOutAt(new ZonedDateTimeFilter());
        }
        return checkOutAt;
    }

    public void setCheckOutAt(ZonedDateTimeFilter checkOutAt) {
        this.checkOutAt = checkOutAt;
    }

    public IntegerFilter getBreakMinutes() {
        return breakMinutes;
    }

    public Optional<IntegerFilter> optionalBreakMinutes() {
        return Optional.ofNullable(breakMinutes);
    }

    public IntegerFilter breakMinutes() {
        if (breakMinutes == null) {
            setBreakMinutes(new IntegerFilter());
        }
        return breakMinutes;
    }

    public void setBreakMinutes(IntegerFilter breakMinutes) {
        this.breakMinutes = breakMinutes;
    }

    public IntegerFilter getWorkedMinutes() {
        return workedMinutes;
    }

    public Optional<IntegerFilter> optionalWorkedMinutes() {
        return Optional.ofNullable(workedMinutes);
    }

    public IntegerFilter workedMinutes() {
        if (workedMinutes == null) {
            setWorkedMinutes(new IntegerFilter());
        }
        return workedMinutes;
    }

    public void setWorkedMinutes(IntegerFilter workedMinutes) {
        this.workedMinutes = workedMinutes;
    }

    public IntegerFilter getOvertimeMinutes() {
        return overtimeMinutes;
    }

    public Optional<IntegerFilter> optionalOvertimeMinutes() {
        return Optional.ofNullable(overtimeMinutes);
    }

    public IntegerFilter overtimeMinutes() {
        if (overtimeMinutes == null) {
            setOvertimeMinutes(new IntegerFilter());
        }
        return overtimeMinutes;
    }

    public void setOvertimeMinutes(IntegerFilter overtimeMinutes) {
        this.overtimeMinutes = overtimeMinutes;
    }

    public IntegerFilter getLateMinutes() {
        return lateMinutes;
    }

    public Optional<IntegerFilter> optionalLateMinutes() {
        return Optional.ofNullable(lateMinutes);
    }

    public IntegerFilter lateMinutes() {
        if (lateMinutes == null) {
            setLateMinutes(new IntegerFilter());
        }
        return lateMinutes;
    }

    public void setLateMinutes(IntegerFilter lateMinutes) {
        this.lateMinutes = lateMinutes;
    }

    public IntegerFilter getEarlyLeaveMinutes() {
        return earlyLeaveMinutes;
    }

    public Optional<IntegerFilter> optionalEarlyLeaveMinutes() {
        return Optional.ofNullable(earlyLeaveMinutes);
    }

    public IntegerFilter earlyLeaveMinutes() {
        if (earlyLeaveMinutes == null) {
            setEarlyLeaveMinutes(new IntegerFilter());
        }
        return earlyLeaveMinutes;
    }

    public void setEarlyLeaveMinutes(IntegerFilter earlyLeaveMinutes) {
        this.earlyLeaveMinutes = earlyLeaveMinutes;
    }

    public AttendanceStatusFilter getStatus() {
        return status;
    }

    public Optional<AttendanceStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public AttendanceStatusFilter status() {
        if (status == null) {
            setStatus(new AttendanceStatusFilter());
        }
        return status;
    }

    public void setStatus(AttendanceStatusFilter status) {
        this.status = status;
    }

    public AttendanceSourceFilter getSource() {
        return source;
    }

    public Optional<AttendanceSourceFilter> optionalSource() {
        return Optional.ofNullable(source);
    }

    public AttendanceSourceFilter source() {
        if (source == null) {
            setSource(new AttendanceSourceFilter());
        }
        return source;
    }

    public void setSource(AttendanceSourceFilter source) {
        this.source = source;
    }

    public StringFilter getCorrectionReason() {
        return correctionReason;
    }

    public Optional<StringFilter> optionalCorrectionReason() {
        return Optional.ofNullable(correctionReason);
    }

    public StringFilter correctionReason() {
        if (correctionReason == null) {
            setCorrectionReason(new StringFilter());
        }
        return correctionReason;
    }

    public void setCorrectionReason(StringFilter correctionReason) {
        this.correctionReason = correctionReason;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getMemberId() {
        return memberId;
    }

    public Optional<LongFilter> optionalMemberId() {
        return Optional.ofNullable(memberId);
    }

    public LongFilter memberId() {
        if (memberId == null) {
            setMemberId(new LongFilter());
        }
        return memberId;
    }

    public void setMemberId(LongFilter memberId) {
        this.memberId = memberId;
    }

    public LongFilter getShiftAssignmentId() {
        return shiftAssignmentId;
    }

    public Optional<LongFilter> optionalShiftAssignmentId() {
        return Optional.ofNullable(shiftAssignmentId);
    }

    public LongFilter shiftAssignmentId() {
        if (shiftAssignmentId == null) {
            setShiftAssignmentId(new LongFilter());
        }
        return shiftAssignmentId;
    }

    public void setShiftAssignmentId(LongFilter shiftAssignmentId) {
        this.shiftAssignmentId = shiftAssignmentId;
    }

    public LongFilter getLeaveRequestId() {
        return leaveRequestId;
    }

    public Optional<LongFilter> optionalLeaveRequestId() {
        return Optional.ofNullable(leaveRequestId);
    }

    public LongFilter leaveRequestId() {
        if (leaveRequestId == null) {
            setLeaveRequestId(new LongFilter());
        }
        return leaveRequestId;
    }

    public void setLeaveRequestId(LongFilter leaveRequestId) {
        this.leaveRequestId = leaveRequestId;
    }

    public LongFilter getCheckInReadId() {
        return checkInReadId;
    }

    public Optional<LongFilter> optionalCheckInReadId() {
        return Optional.ofNullable(checkInReadId);
    }

    public LongFilter checkInReadId() {
        if (checkInReadId == null) {
            setCheckInReadId(new LongFilter());
        }
        return checkInReadId;
    }

    public void setCheckInReadId(LongFilter checkInReadId) {
        this.checkInReadId = checkInReadId;
    }

    public LongFilter getCheckOutReadId() {
        return checkOutReadId;
    }

    public Optional<LongFilter> optionalCheckOutReadId() {
        return Optional.ofNullable(checkOutReadId);
    }

    public LongFilter checkOutReadId() {
        if (checkOutReadId == null) {
            setCheckOutReadId(new LongFilter());
        }
        return checkOutReadId;
    }

    public void setCheckOutReadId(LongFilter checkOutReadId) {
        this.checkOutReadId = checkOutReadId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final AttendanceRecordCriteria that = (AttendanceRecordCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(recordCode, that.recordCode) &&
            Objects.equals(workDate, that.workDate) &&
            Objects.equals(checkInAt, that.checkInAt) &&
            Objects.equals(checkOutAt, that.checkOutAt) &&
            Objects.equals(breakMinutes, that.breakMinutes) &&
            Objects.equals(workedMinutes, that.workedMinutes) &&
            Objects.equals(overtimeMinutes, that.overtimeMinutes) &&
            Objects.equals(lateMinutes, that.lateMinutes) &&
            Objects.equals(earlyLeaveMinutes, that.earlyLeaveMinutes) &&
            Objects.equals(status, that.status) &&
            Objects.equals(source, that.source) &&
            Objects.equals(correctionReason, that.correctionReason) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(memberId, that.memberId) &&
            Objects.equals(shiftAssignmentId, that.shiftAssignmentId) &&
            Objects.equals(leaveRequestId, that.leaveRequestId) &&
            Objects.equals(checkInReadId, that.checkInReadId) &&
            Objects.equals(checkOutReadId, that.checkOutReadId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            recordCode,
            workDate,
            checkInAt,
            checkOutAt,
            breakMinutes,
            workedMinutes,
            overtimeMinutes,
            lateMinutes,
            earlyLeaveMinutes,
            status,
            source,
            correctionReason,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            memberId,
            shiftAssignmentId,
            leaveRequestId,
            checkInReadId,
            checkOutReadId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AttendanceRecordCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRecordCode().map(f -> "recordCode=" + f + ", ").orElse("") +
            optionalWorkDate().map(f -> "workDate=" + f + ", ").orElse("") +
            optionalCheckInAt().map(f -> "checkInAt=" + f + ", ").orElse("") +
            optionalCheckOutAt().map(f -> "checkOutAt=" + f + ", ").orElse("") +
            optionalBreakMinutes().map(f -> "breakMinutes=" + f + ", ").orElse("") +
            optionalWorkedMinutes().map(f -> "workedMinutes=" + f + ", ").orElse("") +
            optionalOvertimeMinutes().map(f -> "overtimeMinutes=" + f + ", ").orElse("") +
            optionalLateMinutes().map(f -> "lateMinutes=" + f + ", ").orElse("") +
            optionalEarlyLeaveMinutes().map(f -> "earlyLeaveMinutes=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalSource().map(f -> "source=" + f + ", ").orElse("") +
            optionalCorrectionReason().map(f -> "correctionReason=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMemberId().map(f -> "memberId=" + f + ", ").orElse("") +
            optionalShiftAssignmentId().map(f -> "shiftAssignmentId=" + f + ", ").orElse("") +
            optionalLeaveRequestId().map(f -> "leaveRequestId=" + f + ", ").orElse("") +
            optionalCheckInReadId().map(f -> "checkInReadId=" + f + ", ").orElse("") +
            optionalCheckOutReadId().map(f -> "checkOutReadId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

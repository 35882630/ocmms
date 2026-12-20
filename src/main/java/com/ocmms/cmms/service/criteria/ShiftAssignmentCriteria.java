package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ShiftAssignmentStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ShiftAssignment} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ShiftAssignmentResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /shift-assignments?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ShiftAssignmentCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ShiftAssignmentStatus
     */
    public static class ShiftAssignmentStatusFilter extends Filter<ShiftAssignmentStatus> {

        public ShiftAssignmentStatusFilter() {}

        public ShiftAssignmentStatusFilter(ShiftAssignmentStatusFilter filter) {
            super(filter);
        }

        @Override
        public ShiftAssignmentStatusFilter copy() {
            return new ShiftAssignmentStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter assignmentCode;

    private StringFilter assignmentRole;

    private ShiftAssignmentStatusFilter status;

    private ZonedDateTimeFilter assignedAt;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter scheduleId;

    private LongFilter memberId;

    private Boolean distinct;

    public ShiftAssignmentCriteria() {}

    public ShiftAssignmentCriteria(ShiftAssignmentCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.assignmentCode = other.optionalAssignmentCode().map(StringFilter::copy).orElse(null);
        this.assignmentRole = other.optionalAssignmentRole().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ShiftAssignmentStatusFilter::copy).orElse(null);
        this.assignedAt = other.optionalAssignedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.scheduleId = other.optionalScheduleId().map(LongFilter::copy).orElse(null);
        this.memberId = other.optionalMemberId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ShiftAssignmentCriteria copy() {
        return new ShiftAssignmentCriteria(this);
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

    public StringFilter getAssignmentCode() {
        return assignmentCode;
    }

    public Optional<StringFilter> optionalAssignmentCode() {
        return Optional.ofNullable(assignmentCode);
    }

    public StringFilter assignmentCode() {
        if (assignmentCode == null) {
            setAssignmentCode(new StringFilter());
        }
        return assignmentCode;
    }

    public void setAssignmentCode(StringFilter assignmentCode) {
        this.assignmentCode = assignmentCode;
    }

    public StringFilter getAssignmentRole() {
        return assignmentRole;
    }

    public Optional<StringFilter> optionalAssignmentRole() {
        return Optional.ofNullable(assignmentRole);
    }

    public StringFilter assignmentRole() {
        if (assignmentRole == null) {
            setAssignmentRole(new StringFilter());
        }
        return assignmentRole;
    }

    public void setAssignmentRole(StringFilter assignmentRole) {
        this.assignmentRole = assignmentRole;
    }

    public ShiftAssignmentStatusFilter getStatus() {
        return status;
    }

    public Optional<ShiftAssignmentStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ShiftAssignmentStatusFilter status() {
        if (status == null) {
            setStatus(new ShiftAssignmentStatusFilter());
        }
        return status;
    }

    public void setStatus(ShiftAssignmentStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getAssignedAt() {
        return assignedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalAssignedAt() {
        return Optional.ofNullable(assignedAt);
    }

    public ZonedDateTimeFilter assignedAt() {
        if (assignedAt == null) {
            setAssignedAt(new ZonedDateTimeFilter());
        }
        return assignedAt;
    }

    public void setAssignedAt(ZonedDateTimeFilter assignedAt) {
        this.assignedAt = assignedAt;
    }

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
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

    public LongFilter getScheduleId() {
        return scheduleId;
    }

    public Optional<LongFilter> optionalScheduleId() {
        return Optional.ofNullable(scheduleId);
    }

    public LongFilter scheduleId() {
        if (scheduleId == null) {
            setScheduleId(new LongFilter());
        }
        return scheduleId;
    }

    public void setScheduleId(LongFilter scheduleId) {
        this.scheduleId = scheduleId;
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
        final ShiftAssignmentCriteria that = (ShiftAssignmentCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(assignmentCode, that.assignmentCode) &&
            Objects.equals(assignmentRole, that.assignmentRole) &&
            Objects.equals(status, that.status) &&
            Objects.equals(assignedAt, that.assignedAt) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(scheduleId, that.scheduleId) &&
            Objects.equals(memberId, that.memberId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            assignmentCode,
            assignmentRole,
            status,
            assignedAt,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            scheduleId,
            memberId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ShiftAssignmentCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalAssignmentCode().map(f -> "assignmentCode=" + f + ", ").orElse("") +
            optionalAssignmentRole().map(f -> "assignmentRole=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalAssignedAt().map(f -> "assignedAt=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalScheduleId().map(f -> "scheduleId=" + f + ", ").orElse("") +
            optionalMemberId().map(f -> "memberId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

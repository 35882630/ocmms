package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.LeaveRequestStatus;
import com.ocmms.cmms.domain.enumeration.LeaveType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.LeaveRequest} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.LeaveRequestResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /leave-requests?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LeaveRequestCriteria implements Serializable, Criteria {

    /**
     * Class for filtering LeaveType
     */
    public static class LeaveTypeFilter extends Filter<LeaveType> {

        public LeaveTypeFilter() {}

        public LeaveTypeFilter(LeaveTypeFilter filter) {
            super(filter);
        }

        @Override
        public LeaveTypeFilter copy() {
            return new LeaveTypeFilter(this);
        }
    }

    /**
     * Class for filtering LeaveRequestStatus
     */
    public static class LeaveRequestStatusFilter extends Filter<LeaveRequestStatus> {

        public LeaveRequestStatusFilter() {}

        public LeaveRequestStatusFilter(LeaveRequestStatusFilter filter) {
            super(filter);
        }

        @Override
        public LeaveRequestStatusFilter copy() {
            return new LeaveRequestStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter requestCode;

    private LeaveTypeFilter leaveType;

    private ZonedDateTimeFilter startDateTime;

    private ZonedDateTimeFilter endDateTime;

    private ZonedDateTimeFilter approveDateTime;

    private LocalDateFilter requestDate;

    private BigDecimalFilter durationHours;

    private StringFilter description;

    private StringFilter attachments;

    private LeaveRequestStatusFilter status;

    private ZonedDateTimeFilter submittedAt;

    private StringFilter decisionComment;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter requestorId;

    private LongFilter approverId;

    private Boolean distinct;

    public LeaveRequestCriteria() {}

    public LeaveRequestCriteria(LeaveRequestCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.requestCode = other.optionalRequestCode().map(StringFilter::copy).orElse(null);
        this.leaveType = other.optionalLeaveType().map(LeaveTypeFilter::copy).orElse(null);
        this.startDateTime = other.optionalStartDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endDateTime = other.optionalEndDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.approveDateTime = other.optionalApproveDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.requestDate = other.optionalRequestDate().map(LocalDateFilter::copy).orElse(null);
        this.durationHours = other.optionalDurationHours().map(BigDecimalFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.attachments = other.optionalAttachments().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(LeaveRequestStatusFilter::copy).orElse(null);
        this.submittedAt = other.optionalSubmittedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.decisionComment = other.optionalDecisionComment().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.requestorId = other.optionalRequestorId().map(LongFilter::copy).orElse(null);
        this.approverId = other.optionalApproverId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public LeaveRequestCriteria copy() {
        return new LeaveRequestCriteria(this);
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

    public StringFilter getRequestCode() {
        return requestCode;
    }

    public Optional<StringFilter> optionalRequestCode() {
        return Optional.ofNullable(requestCode);
    }

    public StringFilter requestCode() {
        if (requestCode == null) {
            setRequestCode(new StringFilter());
        }
        return requestCode;
    }

    public void setRequestCode(StringFilter requestCode) {
        this.requestCode = requestCode;
    }

    public LeaveTypeFilter getLeaveType() {
        return leaveType;
    }

    public Optional<LeaveTypeFilter> optionalLeaveType() {
        return Optional.ofNullable(leaveType);
    }

    public LeaveTypeFilter leaveType() {
        if (leaveType == null) {
            setLeaveType(new LeaveTypeFilter());
        }
        return leaveType;
    }

    public void setLeaveType(LeaveTypeFilter leaveType) {
        this.leaveType = leaveType;
    }

    public ZonedDateTimeFilter getStartDateTime() {
        return startDateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalStartDateTime() {
        return Optional.ofNullable(startDateTime);
    }

    public ZonedDateTimeFilter startDateTime() {
        if (startDateTime == null) {
            setStartDateTime(new ZonedDateTimeFilter());
        }
        return startDateTime;
    }

    public void setStartDateTime(ZonedDateTimeFilter startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTimeFilter getEndDateTime() {
        return endDateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalEndDateTime() {
        return Optional.ofNullable(endDateTime);
    }

    public ZonedDateTimeFilter endDateTime() {
        if (endDateTime == null) {
            setEndDateTime(new ZonedDateTimeFilter());
        }
        return endDateTime;
    }

    public void setEndDateTime(ZonedDateTimeFilter endDateTime) {
        this.endDateTime = endDateTime;
    }

    public ZonedDateTimeFilter getApproveDateTime() {
        return approveDateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalApproveDateTime() {
        return Optional.ofNullable(approveDateTime);
    }

    public ZonedDateTimeFilter approveDateTime() {
        if (approveDateTime == null) {
            setApproveDateTime(new ZonedDateTimeFilter());
        }
        return approveDateTime;
    }

    public void setApproveDateTime(ZonedDateTimeFilter approveDateTime) {
        this.approveDateTime = approveDateTime;
    }

    public LocalDateFilter getRequestDate() {
        return requestDate;
    }

    public Optional<LocalDateFilter> optionalRequestDate() {
        return Optional.ofNullable(requestDate);
    }

    public LocalDateFilter requestDate() {
        if (requestDate == null) {
            setRequestDate(new LocalDateFilter());
        }
        return requestDate;
    }

    public void setRequestDate(LocalDateFilter requestDate) {
        this.requestDate = requestDate;
    }

    public BigDecimalFilter getDurationHours() {
        return durationHours;
    }

    public Optional<BigDecimalFilter> optionalDurationHours() {
        return Optional.ofNullable(durationHours);
    }

    public BigDecimalFilter durationHours() {
        if (durationHours == null) {
            setDurationHours(new BigDecimalFilter());
        }
        return durationHours;
    }

    public void setDurationHours(BigDecimalFilter durationHours) {
        this.durationHours = durationHours;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public StringFilter getAttachments() {
        return attachments;
    }

    public Optional<StringFilter> optionalAttachments() {
        return Optional.ofNullable(attachments);
    }

    public StringFilter attachments() {
        if (attachments == null) {
            setAttachments(new StringFilter());
        }
        return attachments;
    }

    public void setAttachments(StringFilter attachments) {
        this.attachments = attachments;
    }

    public LeaveRequestStatusFilter getStatus() {
        return status;
    }

    public Optional<LeaveRequestStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public LeaveRequestStatusFilter status() {
        if (status == null) {
            setStatus(new LeaveRequestStatusFilter());
        }
        return status;
    }

    public void setStatus(LeaveRequestStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getSubmittedAt() {
        return submittedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalSubmittedAt() {
        return Optional.ofNullable(submittedAt);
    }

    public ZonedDateTimeFilter submittedAt() {
        if (submittedAt == null) {
            setSubmittedAt(new ZonedDateTimeFilter());
        }
        return submittedAt;
    }

    public void setSubmittedAt(ZonedDateTimeFilter submittedAt) {
        this.submittedAt = submittedAt;
    }

    public StringFilter getDecisionComment() {
        return decisionComment;
    }

    public Optional<StringFilter> optionalDecisionComment() {
        return Optional.ofNullable(decisionComment);
    }

    public StringFilter decisionComment() {
        if (decisionComment == null) {
            setDecisionComment(new StringFilter());
        }
        return decisionComment;
    }

    public void setDecisionComment(StringFilter decisionComment) {
        this.decisionComment = decisionComment;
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

    public LongFilter getRequestorId() {
        return requestorId;
    }

    public Optional<LongFilter> optionalRequestorId() {
        return Optional.ofNullable(requestorId);
    }

    public LongFilter requestorId() {
        if (requestorId == null) {
            setRequestorId(new LongFilter());
        }
        return requestorId;
    }

    public void setRequestorId(LongFilter requestorId) {
        this.requestorId = requestorId;
    }

    public LongFilter getApproverId() {
        return approverId;
    }

    public Optional<LongFilter> optionalApproverId() {
        return Optional.ofNullable(approverId);
    }

    public LongFilter approverId() {
        if (approverId == null) {
            setApproverId(new LongFilter());
        }
        return approverId;
    }

    public void setApproverId(LongFilter approverId) {
        this.approverId = approverId;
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
        final LeaveRequestCriteria that = (LeaveRequestCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(requestCode, that.requestCode) &&
            Objects.equals(leaveType, that.leaveType) &&
            Objects.equals(startDateTime, that.startDateTime) &&
            Objects.equals(endDateTime, that.endDateTime) &&
            Objects.equals(approveDateTime, that.approveDateTime) &&
            Objects.equals(requestDate, that.requestDate) &&
            Objects.equals(durationHours, that.durationHours) &&
            Objects.equals(description, that.description) &&
            Objects.equals(attachments, that.attachments) &&
            Objects.equals(status, that.status) &&
            Objects.equals(submittedAt, that.submittedAt) &&
            Objects.equals(decisionComment, that.decisionComment) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(requestorId, that.requestorId) &&
            Objects.equals(approverId, that.approverId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            requestCode,
            leaveType,
            startDateTime,
            endDateTime,
            approveDateTime,
            requestDate,
            durationHours,
            description,
            attachments,
            status,
            submittedAt,
            decisionComment,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            requestorId,
            approverId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LeaveRequestCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRequestCode().map(f -> "requestCode=" + f + ", ").orElse("") +
            optionalLeaveType().map(f -> "leaveType=" + f + ", ").orElse("") +
            optionalStartDateTime().map(f -> "startDateTime=" + f + ", ").orElse("") +
            optionalEndDateTime().map(f -> "endDateTime=" + f + ", ").orElse("") +
            optionalApproveDateTime().map(f -> "approveDateTime=" + f + ", ").orElse("") +
            optionalRequestDate().map(f -> "requestDate=" + f + ", ").orElse("") +
            optionalDurationHours().map(f -> "durationHours=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalAttachments().map(f -> "attachments=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalSubmittedAt().map(f -> "submittedAt=" + f + ", ").orElse("") +
            optionalDecisionComment().map(f -> "decisionComment=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalRequestorId().map(f -> "requestorId=" + f + ", ").orElse("") +
            optionalApproverId().map(f -> "approverId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

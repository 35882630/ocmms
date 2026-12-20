package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.CompensationType;
import com.ocmms.cmms.domain.enumeration.OvertimeRate;
import com.ocmms.cmms.domain.enumeration.OvertimeRequestStatus;
import com.ocmms.cmms.domain.enumeration.OvertimeType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.OvertimeRegister} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.OvertimeRegisterResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /overtime-registers?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OvertimeRegisterCriteria implements Serializable, Criteria {

    /**
     * Class for filtering OvertimeRate
     */
    public static class OvertimeRateFilter extends Filter<OvertimeRate> {

        public OvertimeRateFilter() {}

        public OvertimeRateFilter(OvertimeRateFilter filter) {
            super(filter);
        }

        @Override
        public OvertimeRateFilter copy() {
            return new OvertimeRateFilter(this);
        }
    }

    /**
     * Class for filtering OvertimeType
     */
    public static class OvertimeTypeFilter extends Filter<OvertimeType> {

        public OvertimeTypeFilter() {}

        public OvertimeTypeFilter(OvertimeTypeFilter filter) {
            super(filter);
        }

        @Override
        public OvertimeTypeFilter copy() {
            return new OvertimeTypeFilter(this);
        }
    }

    /**
     * Class for filtering CompensationType
     */
    public static class CompensationTypeFilter extends Filter<CompensationType> {

        public CompensationTypeFilter() {}

        public CompensationTypeFilter(CompensationTypeFilter filter) {
            super(filter);
        }

        @Override
        public CompensationTypeFilter copy() {
            return new CompensationTypeFilter(this);
        }
    }

    /**
     * Class for filtering OvertimeRequestStatus
     */
    public static class OvertimeRequestStatusFilter extends Filter<OvertimeRequestStatus> {

        public OvertimeRequestStatusFilter() {}

        public OvertimeRequestStatusFilter(OvertimeRequestStatusFilter filter) {
            super(filter);
        }

        @Override
        public OvertimeRequestStatusFilter copy() {
            return new OvertimeRequestStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter requestCode;

    private ZonedDateTimeFilter startDateTime;

    private ZonedDateTimeFilter endDateTime;

    private StringFilter description;

    private BigDecimalFilter overtimeHours;

    private BigDecimalFilter approvedHours;

    private BigDecimalFilter confirmedHours;

    private OvertimeRateFilter payroll;

    private OvertimeTypeFilter overtimeType;

    private CompensationTypeFilter compensationType;

    private OvertimeRequestStatusFilter status;

    private ZonedDateTimeFilter submittedAt;

    private LocalDateFilter requestDate;

    private LocalDateFilter requestApproveDate;

    private LocalDateFilter confirmApproveDate;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter requesterId;

    private LongFilter approvedById;

    private LongFilter confirmedById;

    private Boolean distinct;

    public OvertimeRegisterCriteria() {}

    public OvertimeRegisterCriteria(OvertimeRegisterCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.requestCode = other.optionalRequestCode().map(StringFilter::copy).orElse(null);
        this.startDateTime = other.optionalStartDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endDateTime = other.optionalEndDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.overtimeHours = other.optionalOvertimeHours().map(BigDecimalFilter::copy).orElse(null);
        this.approvedHours = other.optionalApprovedHours().map(BigDecimalFilter::copy).orElse(null);
        this.confirmedHours = other.optionalConfirmedHours().map(BigDecimalFilter::copy).orElse(null);
        this.payroll = other.optionalPayroll().map(OvertimeRateFilter::copy).orElse(null);
        this.overtimeType = other.optionalOvertimeType().map(OvertimeTypeFilter::copy).orElse(null);
        this.compensationType = other.optionalCompensationType().map(CompensationTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(OvertimeRequestStatusFilter::copy).orElse(null);
        this.submittedAt = other.optionalSubmittedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.requestDate = other.optionalRequestDate().map(LocalDateFilter::copy).orElse(null);
        this.requestApproveDate = other.optionalRequestApproveDate().map(LocalDateFilter::copy).orElse(null);
        this.confirmApproveDate = other.optionalConfirmApproveDate().map(LocalDateFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.requesterId = other.optionalRequesterId().map(LongFilter::copy).orElse(null);
        this.approvedById = other.optionalApprovedById().map(LongFilter::copy).orElse(null);
        this.confirmedById = other.optionalConfirmedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public OvertimeRegisterCriteria copy() {
        return new OvertimeRegisterCriteria(this);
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

    public BigDecimalFilter getOvertimeHours() {
        return overtimeHours;
    }

    public Optional<BigDecimalFilter> optionalOvertimeHours() {
        return Optional.ofNullable(overtimeHours);
    }

    public BigDecimalFilter overtimeHours() {
        if (overtimeHours == null) {
            setOvertimeHours(new BigDecimalFilter());
        }
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimalFilter overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimalFilter getApprovedHours() {
        return approvedHours;
    }

    public Optional<BigDecimalFilter> optionalApprovedHours() {
        return Optional.ofNullable(approvedHours);
    }

    public BigDecimalFilter approvedHours() {
        if (approvedHours == null) {
            setApprovedHours(new BigDecimalFilter());
        }
        return approvedHours;
    }

    public void setApprovedHours(BigDecimalFilter approvedHours) {
        this.approvedHours = approvedHours;
    }

    public BigDecimalFilter getConfirmedHours() {
        return confirmedHours;
    }

    public Optional<BigDecimalFilter> optionalConfirmedHours() {
        return Optional.ofNullable(confirmedHours);
    }

    public BigDecimalFilter confirmedHours() {
        if (confirmedHours == null) {
            setConfirmedHours(new BigDecimalFilter());
        }
        return confirmedHours;
    }

    public void setConfirmedHours(BigDecimalFilter confirmedHours) {
        this.confirmedHours = confirmedHours;
    }

    public OvertimeRateFilter getPayroll() {
        return payroll;
    }

    public Optional<OvertimeRateFilter> optionalPayroll() {
        return Optional.ofNullable(payroll);
    }

    public OvertimeRateFilter payroll() {
        if (payroll == null) {
            setPayroll(new OvertimeRateFilter());
        }
        return payroll;
    }

    public void setPayroll(OvertimeRateFilter payroll) {
        this.payroll = payroll;
    }

    public OvertimeTypeFilter getOvertimeType() {
        return overtimeType;
    }

    public Optional<OvertimeTypeFilter> optionalOvertimeType() {
        return Optional.ofNullable(overtimeType);
    }

    public OvertimeTypeFilter overtimeType() {
        if (overtimeType == null) {
            setOvertimeType(new OvertimeTypeFilter());
        }
        return overtimeType;
    }

    public void setOvertimeType(OvertimeTypeFilter overtimeType) {
        this.overtimeType = overtimeType;
    }

    public CompensationTypeFilter getCompensationType() {
        return compensationType;
    }

    public Optional<CompensationTypeFilter> optionalCompensationType() {
        return Optional.ofNullable(compensationType);
    }

    public CompensationTypeFilter compensationType() {
        if (compensationType == null) {
            setCompensationType(new CompensationTypeFilter());
        }
        return compensationType;
    }

    public void setCompensationType(CompensationTypeFilter compensationType) {
        this.compensationType = compensationType;
    }

    public OvertimeRequestStatusFilter getStatus() {
        return status;
    }

    public Optional<OvertimeRequestStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public OvertimeRequestStatusFilter status() {
        if (status == null) {
            setStatus(new OvertimeRequestStatusFilter());
        }
        return status;
    }

    public void setStatus(OvertimeRequestStatusFilter status) {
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

    public LocalDateFilter getRequestApproveDate() {
        return requestApproveDate;
    }

    public Optional<LocalDateFilter> optionalRequestApproveDate() {
        return Optional.ofNullable(requestApproveDate);
    }

    public LocalDateFilter requestApproveDate() {
        if (requestApproveDate == null) {
            setRequestApproveDate(new LocalDateFilter());
        }
        return requestApproveDate;
    }

    public void setRequestApproveDate(LocalDateFilter requestApproveDate) {
        this.requestApproveDate = requestApproveDate;
    }

    public LocalDateFilter getConfirmApproveDate() {
        return confirmApproveDate;
    }

    public Optional<LocalDateFilter> optionalConfirmApproveDate() {
        return Optional.ofNullable(confirmApproveDate);
    }

    public LocalDateFilter confirmApproveDate() {
        if (confirmApproveDate == null) {
            setConfirmApproveDate(new LocalDateFilter());
        }
        return confirmApproveDate;
    }

    public void setConfirmApproveDate(LocalDateFilter confirmApproveDate) {
        this.confirmApproveDate = confirmApproveDate;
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

    public LongFilter getRequesterId() {
        return requesterId;
    }

    public Optional<LongFilter> optionalRequesterId() {
        return Optional.ofNullable(requesterId);
    }

    public LongFilter requesterId() {
        if (requesterId == null) {
            setRequesterId(new LongFilter());
        }
        return requesterId;
    }

    public void setRequesterId(LongFilter requesterId) {
        this.requesterId = requesterId;
    }

    public LongFilter getApprovedById() {
        return approvedById;
    }

    public Optional<LongFilter> optionalApprovedById() {
        return Optional.ofNullable(approvedById);
    }

    public LongFilter approvedById() {
        if (approvedById == null) {
            setApprovedById(new LongFilter());
        }
        return approvedById;
    }

    public void setApprovedById(LongFilter approvedById) {
        this.approvedById = approvedById;
    }

    public LongFilter getConfirmedById() {
        return confirmedById;
    }

    public Optional<LongFilter> optionalConfirmedById() {
        return Optional.ofNullable(confirmedById);
    }

    public LongFilter confirmedById() {
        if (confirmedById == null) {
            setConfirmedById(new LongFilter());
        }
        return confirmedById;
    }

    public void setConfirmedById(LongFilter confirmedById) {
        this.confirmedById = confirmedById;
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
        final OvertimeRegisterCriteria that = (OvertimeRegisterCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(requestCode, that.requestCode) &&
            Objects.equals(startDateTime, that.startDateTime) &&
            Objects.equals(endDateTime, that.endDateTime) &&
            Objects.equals(description, that.description) &&
            Objects.equals(overtimeHours, that.overtimeHours) &&
            Objects.equals(approvedHours, that.approvedHours) &&
            Objects.equals(confirmedHours, that.confirmedHours) &&
            Objects.equals(payroll, that.payroll) &&
            Objects.equals(overtimeType, that.overtimeType) &&
            Objects.equals(compensationType, that.compensationType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(submittedAt, that.submittedAt) &&
            Objects.equals(requestDate, that.requestDate) &&
            Objects.equals(requestApproveDate, that.requestApproveDate) &&
            Objects.equals(confirmApproveDate, that.confirmApproveDate) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(requesterId, that.requesterId) &&
            Objects.equals(approvedById, that.approvedById) &&
            Objects.equals(confirmedById, that.confirmedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            requestCode,
            startDateTime,
            endDateTime,
            description,
            overtimeHours,
            approvedHours,
            confirmedHours,
            payroll,
            overtimeType,
            compensationType,
            status,
            submittedAt,
            requestDate,
            requestApproveDate,
            confirmApproveDate,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            requesterId,
            approvedById,
            confirmedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OvertimeRegisterCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRequestCode().map(f -> "requestCode=" + f + ", ").orElse("") +
            optionalStartDateTime().map(f -> "startDateTime=" + f + ", ").orElse("") +
            optionalEndDateTime().map(f -> "endDateTime=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalOvertimeHours().map(f -> "overtimeHours=" + f + ", ").orElse("") +
            optionalApprovedHours().map(f -> "approvedHours=" + f + ", ").orElse("") +
            optionalConfirmedHours().map(f -> "confirmedHours=" + f + ", ").orElse("") +
            optionalPayroll().map(f -> "payroll=" + f + ", ").orElse("") +
            optionalOvertimeType().map(f -> "overtimeType=" + f + ", ").orElse("") +
            optionalCompensationType().map(f -> "compensationType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalSubmittedAt().map(f -> "submittedAt=" + f + ", ").orElse("") +
            optionalRequestDate().map(f -> "requestDate=" + f + ", ").orElse("") +
            optionalRequestApproveDate().map(f -> "requestApproveDate=" + f + ", ").orElse("") +
            optionalConfirmApproveDate().map(f -> "confirmApproveDate=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalRequesterId().map(f -> "requesterId=" + f + ", ").orElse("") +
            optionalApprovedById().map(f -> "approvedById=" + f + ", ").orElse("") +
            optionalConfirmedById().map(f -> "confirmedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

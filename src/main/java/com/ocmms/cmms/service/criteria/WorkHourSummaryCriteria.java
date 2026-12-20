package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.WorkHourPeriodType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.WorkHourSummary} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.WorkHourSummaryResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /work-hour-summaries?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkHourSummaryCriteria implements Serializable, Criteria {

    /**
     * Class for filtering WorkHourPeriodType
     */
    public static class WorkHourPeriodTypeFilter extends Filter<WorkHourPeriodType> {

        public WorkHourPeriodTypeFilter() {}

        public WorkHourPeriodTypeFilter(WorkHourPeriodTypeFilter filter) {
            super(filter);
        }

        @Override
        public WorkHourPeriodTypeFilter copy() {
            return new WorkHourPeriodTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private WorkHourPeriodTypeFilter periodType;

    private LocalDateFilter periodStart;

    private LocalDateFilter periodEnd;

    private BigDecimalFilter scheduledHours;

    private BigDecimalFilter actualHours;

    private BigDecimalFilter regularHours;

    private BigDecimalFilter overtimeHours;

    private BigDecimalFilter approvedOvertimeHours;

    private BigDecimalFilter leaveHours;

    private BigDecimalFilter absenceHours;

    private IntegerFilter lateCount;

    private ZonedDateTimeFilter calculatedAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter memberId;

    private LongFilter plantSectionId;

    private Boolean distinct;

    public WorkHourSummaryCriteria() {}

    public WorkHourSummaryCriteria(WorkHourSummaryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.periodType = other.optionalPeriodType().map(WorkHourPeriodTypeFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(LocalDateFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(LocalDateFilter::copy).orElse(null);
        this.scheduledHours = other.optionalScheduledHours().map(BigDecimalFilter::copy).orElse(null);
        this.actualHours = other.optionalActualHours().map(BigDecimalFilter::copy).orElse(null);
        this.regularHours = other.optionalRegularHours().map(BigDecimalFilter::copy).orElse(null);
        this.overtimeHours = other.optionalOvertimeHours().map(BigDecimalFilter::copy).orElse(null);
        this.approvedOvertimeHours = other.optionalApprovedOvertimeHours().map(BigDecimalFilter::copy).orElse(null);
        this.leaveHours = other.optionalLeaveHours().map(BigDecimalFilter::copy).orElse(null);
        this.absenceHours = other.optionalAbsenceHours().map(BigDecimalFilter::copy).orElse(null);
        this.lateCount = other.optionalLateCount().map(IntegerFilter::copy).orElse(null);
        this.calculatedAt = other.optionalCalculatedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.memberId = other.optionalMemberId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WorkHourSummaryCriteria copy() {
        return new WorkHourSummaryCriteria(this);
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

    public WorkHourPeriodTypeFilter getPeriodType() {
        return periodType;
    }

    public Optional<WorkHourPeriodTypeFilter> optionalPeriodType() {
        return Optional.ofNullable(periodType);
    }

    public WorkHourPeriodTypeFilter periodType() {
        if (periodType == null) {
            setPeriodType(new WorkHourPeriodTypeFilter());
        }
        return periodType;
    }

    public void setPeriodType(WorkHourPeriodTypeFilter periodType) {
        this.periodType = periodType;
    }

    public LocalDateFilter getPeriodStart() {
        return periodStart;
    }

    public Optional<LocalDateFilter> optionalPeriodStart() {
        return Optional.ofNullable(periodStart);
    }

    public LocalDateFilter periodStart() {
        if (periodStart == null) {
            setPeriodStart(new LocalDateFilter());
        }
        return periodStart;
    }

    public void setPeriodStart(LocalDateFilter periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDateFilter getPeriodEnd() {
        return periodEnd;
    }

    public Optional<LocalDateFilter> optionalPeriodEnd() {
        return Optional.ofNullable(periodEnd);
    }

    public LocalDateFilter periodEnd() {
        if (periodEnd == null) {
            setPeriodEnd(new LocalDateFilter());
        }
        return periodEnd;
    }

    public void setPeriodEnd(LocalDateFilter periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimalFilter getScheduledHours() {
        return scheduledHours;
    }

    public Optional<BigDecimalFilter> optionalScheduledHours() {
        return Optional.ofNullable(scheduledHours);
    }

    public BigDecimalFilter scheduledHours() {
        if (scheduledHours == null) {
            setScheduledHours(new BigDecimalFilter());
        }
        return scheduledHours;
    }

    public void setScheduledHours(BigDecimalFilter scheduledHours) {
        this.scheduledHours = scheduledHours;
    }

    public BigDecimalFilter getActualHours() {
        return actualHours;
    }

    public Optional<BigDecimalFilter> optionalActualHours() {
        return Optional.ofNullable(actualHours);
    }

    public BigDecimalFilter actualHours() {
        if (actualHours == null) {
            setActualHours(new BigDecimalFilter());
        }
        return actualHours;
    }

    public void setActualHours(BigDecimalFilter actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimalFilter getRegularHours() {
        return regularHours;
    }

    public Optional<BigDecimalFilter> optionalRegularHours() {
        return Optional.ofNullable(regularHours);
    }

    public BigDecimalFilter regularHours() {
        if (regularHours == null) {
            setRegularHours(new BigDecimalFilter());
        }
        return regularHours;
    }

    public void setRegularHours(BigDecimalFilter regularHours) {
        this.regularHours = regularHours;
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

    public BigDecimalFilter getApprovedOvertimeHours() {
        return approvedOvertimeHours;
    }

    public Optional<BigDecimalFilter> optionalApprovedOvertimeHours() {
        return Optional.ofNullable(approvedOvertimeHours);
    }

    public BigDecimalFilter approvedOvertimeHours() {
        if (approvedOvertimeHours == null) {
            setApprovedOvertimeHours(new BigDecimalFilter());
        }
        return approvedOvertimeHours;
    }

    public void setApprovedOvertimeHours(BigDecimalFilter approvedOvertimeHours) {
        this.approvedOvertimeHours = approvedOvertimeHours;
    }

    public BigDecimalFilter getLeaveHours() {
        return leaveHours;
    }

    public Optional<BigDecimalFilter> optionalLeaveHours() {
        return Optional.ofNullable(leaveHours);
    }

    public BigDecimalFilter leaveHours() {
        if (leaveHours == null) {
            setLeaveHours(new BigDecimalFilter());
        }
        return leaveHours;
    }

    public void setLeaveHours(BigDecimalFilter leaveHours) {
        this.leaveHours = leaveHours;
    }

    public BigDecimalFilter getAbsenceHours() {
        return absenceHours;
    }

    public Optional<BigDecimalFilter> optionalAbsenceHours() {
        return Optional.ofNullable(absenceHours);
    }

    public BigDecimalFilter absenceHours() {
        if (absenceHours == null) {
            setAbsenceHours(new BigDecimalFilter());
        }
        return absenceHours;
    }

    public void setAbsenceHours(BigDecimalFilter absenceHours) {
        this.absenceHours = absenceHours;
    }

    public IntegerFilter getLateCount() {
        return lateCount;
    }

    public Optional<IntegerFilter> optionalLateCount() {
        return Optional.ofNullable(lateCount);
    }

    public IntegerFilter lateCount() {
        if (lateCount == null) {
            setLateCount(new IntegerFilter());
        }
        return lateCount;
    }

    public void setLateCount(IntegerFilter lateCount) {
        this.lateCount = lateCount;
    }

    public ZonedDateTimeFilter getCalculatedAt() {
        return calculatedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalCalculatedAt() {
        return Optional.ofNullable(calculatedAt);
    }

    public ZonedDateTimeFilter calculatedAt() {
        if (calculatedAt == null) {
            setCalculatedAt(new ZonedDateTimeFilter());
        }
        return calculatedAt;
    }

    public void setCalculatedAt(ZonedDateTimeFilter calculatedAt) {
        this.calculatedAt = calculatedAt;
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

    public LongFilter getPlantSectionId() {
        return plantSectionId;
    }

    public Optional<LongFilter> optionalPlantSectionId() {
        return Optional.ofNullable(plantSectionId);
    }

    public LongFilter plantSectionId() {
        if (plantSectionId == null) {
            setPlantSectionId(new LongFilter());
        }
        return plantSectionId;
    }

    public void setPlantSectionId(LongFilter plantSectionId) {
        this.plantSectionId = plantSectionId;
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
        final WorkHourSummaryCriteria that = (WorkHourSummaryCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(periodType, that.periodType) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(scheduledHours, that.scheduledHours) &&
            Objects.equals(actualHours, that.actualHours) &&
            Objects.equals(regularHours, that.regularHours) &&
            Objects.equals(overtimeHours, that.overtimeHours) &&
            Objects.equals(approvedOvertimeHours, that.approvedOvertimeHours) &&
            Objects.equals(leaveHours, that.leaveHours) &&
            Objects.equals(absenceHours, that.absenceHours) &&
            Objects.equals(lateCount, that.lateCount) &&
            Objects.equals(calculatedAt, that.calculatedAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(memberId, that.memberId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            periodType,
            periodStart,
            periodEnd,
            scheduledHours,
            actualHours,
            regularHours,
            overtimeHours,
            approvedOvertimeHours,
            leaveHours,
            absenceHours,
            lateCount,
            calculatedAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            memberId,
            plantSectionId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkHourSummaryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalPeriodType().map(f -> "periodType=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalScheduledHours().map(f -> "scheduledHours=" + f + ", ").orElse("") +
            optionalActualHours().map(f -> "actualHours=" + f + ", ").orElse("") +
            optionalRegularHours().map(f -> "regularHours=" + f + ", ").orElse("") +
            optionalOvertimeHours().map(f -> "overtimeHours=" + f + ", ").orElse("") +
            optionalApprovedOvertimeHours().map(f -> "approvedOvertimeHours=" + f + ", ").orElse("") +
            optionalLeaveHours().map(f -> "leaveHours=" + f + ", ").orElse("") +
            optionalAbsenceHours().map(f -> "absenceHours=" + f + ", ").orElse("") +
            optionalLateCount().map(f -> "lateCount=" + f + ", ").orElse("") +
            optionalCalculatedAt().map(f -> "calculatedAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMemberId().map(f -> "memberId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

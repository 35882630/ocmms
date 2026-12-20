package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.SafetyDayType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SafetyOperationDay} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SafetyOperationDayResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /safety-operation-days?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SafetyOperationDayCriteria implements Serializable, Criteria {

    /**
     * Class for filtering SafetyDayType
     */
    public static class SafetyDayTypeFilter extends Filter<SafetyDayType> {

        public SafetyDayTypeFilter() {}

        public SafetyDayTypeFilter(SafetyDayTypeFilter filter) {
            super(filter);
        }

        @Override
        public SafetyDayTypeFilter copy() {
            return new SafetyDayTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private SafetyDayTypeFilter safetyDayType;

    private ZonedDateTimeFilter startDay;

    private IntegerFilter days;

    private ZonedDateTimeFilter endDay;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public SafetyOperationDayCriteria() {}

    public SafetyOperationDayCriteria(SafetyOperationDayCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.safetyDayType = other.optionalSafetyDayType().map(SafetyDayTypeFilter::copy).orElse(null);
        this.startDay = other.optionalStartDay().map(ZonedDateTimeFilter::copy).orElse(null);
        this.days = other.optionalDays().map(IntegerFilter::copy).orElse(null);
        this.endDay = other.optionalEndDay().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SafetyOperationDayCriteria copy() {
        return new SafetyOperationDayCriteria(this);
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

    public SafetyDayTypeFilter getSafetyDayType() {
        return safetyDayType;
    }

    public Optional<SafetyDayTypeFilter> optionalSafetyDayType() {
        return Optional.ofNullable(safetyDayType);
    }

    public SafetyDayTypeFilter safetyDayType() {
        if (safetyDayType == null) {
            setSafetyDayType(new SafetyDayTypeFilter());
        }
        return safetyDayType;
    }

    public void setSafetyDayType(SafetyDayTypeFilter safetyDayType) {
        this.safetyDayType = safetyDayType;
    }

    public ZonedDateTimeFilter getStartDay() {
        return startDay;
    }

    public Optional<ZonedDateTimeFilter> optionalStartDay() {
        return Optional.ofNullable(startDay);
    }

    public ZonedDateTimeFilter startDay() {
        if (startDay == null) {
            setStartDay(new ZonedDateTimeFilter());
        }
        return startDay;
    }

    public void setStartDay(ZonedDateTimeFilter startDay) {
        this.startDay = startDay;
    }

    public IntegerFilter getDays() {
        return days;
    }

    public Optional<IntegerFilter> optionalDays() {
        return Optional.ofNullable(days);
    }

    public IntegerFilter days() {
        if (days == null) {
            setDays(new IntegerFilter());
        }
        return days;
    }

    public void setDays(IntegerFilter days) {
        this.days = days;
    }

    public ZonedDateTimeFilter getEndDay() {
        return endDay;
    }

    public Optional<ZonedDateTimeFilter> optionalEndDay() {
        return Optional.ofNullable(endDay);
    }

    public ZonedDateTimeFilter endDay() {
        if (endDay == null) {
            setEndDay(new ZonedDateTimeFilter());
        }
        return endDay;
    }

    public void setEndDay(ZonedDateTimeFilter endDay) {
        this.endDay = endDay;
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
        final SafetyOperationDayCriteria that = (SafetyOperationDayCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(safetyDayType, that.safetyDayType) &&
            Objects.equals(startDay, that.startDay) &&
            Objects.equals(days, that.days) &&
            Objects.equals(endDay, that.endDay) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            safetyDayType,
            startDay,
            days,
            endDay,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SafetyOperationDayCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSafetyDayType().map(f -> "safetyDayType=" + f + ", ").orElse("") +
            optionalStartDay().map(f -> "startDay=" + f + ", ").orElse("") +
            optionalDays().map(f -> "days=" + f + ", ").orElse("") +
            optionalEndDay().map(f -> "endDay=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

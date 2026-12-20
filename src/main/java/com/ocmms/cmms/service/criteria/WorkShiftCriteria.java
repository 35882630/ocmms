package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.WorkShiftType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.WorkShift} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.WorkShiftResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /work-shifts?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkShiftCriteria implements Serializable, Criteria {

    /**
     * Class for filtering WorkShiftType
     */
    public static class WorkShiftTypeFilter extends Filter<WorkShiftType> {

        public WorkShiftTypeFilter() {}

        public WorkShiftTypeFilter(WorkShiftTypeFilter filter) {
            super(filter);
        }

        @Override
        public WorkShiftTypeFilter copy() {
            return new WorkShiftTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter shiftCode;

    private StringFilter name;

    private WorkShiftTypeFilter shiftType;

    private ZonedDateTimeFilter startTime;

    private ZonedDateTimeFilter endTime;

    private IntegerFilter breakMinutes;

    private BooleanFilter crossesMidnight;

    private BooleanFilter active;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public WorkShiftCriteria() {}

    public WorkShiftCriteria(WorkShiftCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.shiftCode = other.optionalShiftCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.shiftType = other.optionalShiftType().map(WorkShiftTypeFilter::copy).orElse(null);
        this.startTime = other.optionalStartTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endTime = other.optionalEndTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.breakMinutes = other.optionalBreakMinutes().map(IntegerFilter::copy).orElse(null);
        this.crossesMidnight = other.optionalCrossesMidnight().map(BooleanFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WorkShiftCriteria copy() {
        return new WorkShiftCriteria(this);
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

    public StringFilter getShiftCode() {
        return shiftCode;
    }

    public Optional<StringFilter> optionalShiftCode() {
        return Optional.ofNullable(shiftCode);
    }

    public StringFilter shiftCode() {
        if (shiftCode == null) {
            setShiftCode(new StringFilter());
        }
        return shiftCode;
    }

    public void setShiftCode(StringFilter shiftCode) {
        this.shiftCode = shiftCode;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public WorkShiftTypeFilter getShiftType() {
        return shiftType;
    }

    public Optional<WorkShiftTypeFilter> optionalShiftType() {
        return Optional.ofNullable(shiftType);
    }

    public WorkShiftTypeFilter shiftType() {
        if (shiftType == null) {
            setShiftType(new WorkShiftTypeFilter());
        }
        return shiftType;
    }

    public void setShiftType(WorkShiftTypeFilter shiftType) {
        this.shiftType = shiftType;
    }

    public ZonedDateTimeFilter getStartTime() {
        return startTime;
    }

    public Optional<ZonedDateTimeFilter> optionalStartTime() {
        return Optional.ofNullable(startTime);
    }

    public ZonedDateTimeFilter startTime() {
        if (startTime == null) {
            setStartTime(new ZonedDateTimeFilter());
        }
        return startTime;
    }

    public void setStartTime(ZonedDateTimeFilter startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTimeFilter getEndTime() {
        return endTime;
    }

    public Optional<ZonedDateTimeFilter> optionalEndTime() {
        return Optional.ofNullable(endTime);
    }

    public ZonedDateTimeFilter endTime() {
        if (endTime == null) {
            setEndTime(new ZonedDateTimeFilter());
        }
        return endTime;
    }

    public void setEndTime(ZonedDateTimeFilter endTime) {
        this.endTime = endTime;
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

    public BooleanFilter getCrossesMidnight() {
        return crossesMidnight;
    }

    public Optional<BooleanFilter> optionalCrossesMidnight() {
        return Optional.ofNullable(crossesMidnight);
    }

    public BooleanFilter crossesMidnight() {
        if (crossesMidnight == null) {
            setCrossesMidnight(new BooleanFilter());
        }
        return crossesMidnight;
    }

    public void setCrossesMidnight(BooleanFilter crossesMidnight) {
        this.crossesMidnight = crossesMidnight;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public Optional<BooleanFilter> optionalActive() {
        return Optional.ofNullable(active);
    }

    public BooleanFilter active() {
        if (active == null) {
            setActive(new BooleanFilter());
        }
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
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
        final WorkShiftCriteria that = (WorkShiftCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(shiftCode, that.shiftCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(shiftType, that.shiftType) &&
            Objects.equals(startTime, that.startTime) &&
            Objects.equals(endTime, that.endTime) &&
            Objects.equals(breakMinutes, that.breakMinutes) &&
            Objects.equals(crossesMidnight, that.crossesMidnight) &&
            Objects.equals(active, that.active) &&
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
            shiftCode,
            name,
            shiftType,
            startTime,
            endTime,
            breakMinutes,
            crossesMidnight,
            active,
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
        return "WorkShiftCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalShiftCode().map(f -> "shiftCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalShiftType().map(f -> "shiftType=" + f + ", ").orElse("") +
            optionalStartTime().map(f -> "startTime=" + f + ", ").orElse("") +
            optionalEndTime().map(f -> "endTime=" + f + ", ").orElse("") +
            optionalBreakMinutes().map(f -> "breakMinutes=" + f + ", ").orElse("") +
            optionalCrossesMidnight().map(f -> "crossesMidnight=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

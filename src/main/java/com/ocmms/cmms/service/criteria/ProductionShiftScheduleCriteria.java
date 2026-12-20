package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ShiftScheduleStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProductionShiftSchedule} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProductionShiftScheduleResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /production-shift-schedules?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductionShiftScheduleCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ShiftScheduleStatus
     */
    public static class ShiftScheduleStatusFilter extends Filter<ShiftScheduleStatus> {

        public ShiftScheduleStatusFilter() {}

        public ShiftScheduleStatusFilter(ShiftScheduleStatusFilter filter) {
            super(filter);
        }

        @Override
        public ShiftScheduleStatusFilter copy() {
            return new ShiftScheduleStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter scheduleCode;

    private LocalDateFilter workDate;

    private ZonedDateTimeFilter plannedStart;

    private ZonedDateTimeFilter plannedEnd;

    private BigDecimalFilter plannedQuantity;

    private ShiftScheduleStatusFilter status;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter workShiftId;

    private LongFilter plantSectionId;

    private LongFilter processOrderId;

    private Boolean distinct;

    public ProductionShiftScheduleCriteria() {}

    public ProductionShiftScheduleCriteria(ProductionShiftScheduleCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.scheduleCode = other.optionalScheduleCode().map(StringFilter::copy).orElse(null);
        this.workDate = other.optionalWorkDate().map(LocalDateFilter::copy).orElse(null);
        this.plannedStart = other.optionalPlannedStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.plannedEnd = other.optionalPlannedEnd().map(ZonedDateTimeFilter::copy).orElse(null);
        this.plannedQuantity = other.optionalPlannedQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ShiftScheduleStatusFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.workShiftId = other.optionalWorkShiftId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.processOrderId = other.optionalProcessOrderId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProductionShiftScheduleCriteria copy() {
        return new ProductionShiftScheduleCriteria(this);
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

    public StringFilter getScheduleCode() {
        return scheduleCode;
    }

    public Optional<StringFilter> optionalScheduleCode() {
        return Optional.ofNullable(scheduleCode);
    }

    public StringFilter scheduleCode() {
        if (scheduleCode == null) {
            setScheduleCode(new StringFilter());
        }
        return scheduleCode;
    }

    public void setScheduleCode(StringFilter scheduleCode) {
        this.scheduleCode = scheduleCode;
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

    public ZonedDateTimeFilter getPlannedStart() {
        return plannedStart;
    }

    public Optional<ZonedDateTimeFilter> optionalPlannedStart() {
        return Optional.ofNullable(plannedStart);
    }

    public ZonedDateTimeFilter plannedStart() {
        if (plannedStart == null) {
            setPlannedStart(new ZonedDateTimeFilter());
        }
        return plannedStart;
    }

    public void setPlannedStart(ZonedDateTimeFilter plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTimeFilter getPlannedEnd() {
        return plannedEnd;
    }

    public Optional<ZonedDateTimeFilter> optionalPlannedEnd() {
        return Optional.ofNullable(plannedEnd);
    }

    public ZonedDateTimeFilter plannedEnd() {
        if (plannedEnd == null) {
            setPlannedEnd(new ZonedDateTimeFilter());
        }
        return plannedEnd;
    }

    public void setPlannedEnd(ZonedDateTimeFilter plannedEnd) {
        this.plannedEnd = plannedEnd;
    }

    public BigDecimalFilter getPlannedQuantity() {
        return plannedQuantity;
    }

    public Optional<BigDecimalFilter> optionalPlannedQuantity() {
        return Optional.ofNullable(plannedQuantity);
    }

    public BigDecimalFilter plannedQuantity() {
        if (plannedQuantity == null) {
            setPlannedQuantity(new BigDecimalFilter());
        }
        return plannedQuantity;
    }

    public void setPlannedQuantity(BigDecimalFilter plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public ShiftScheduleStatusFilter getStatus() {
        return status;
    }

    public Optional<ShiftScheduleStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ShiftScheduleStatusFilter status() {
        if (status == null) {
            setStatus(new ShiftScheduleStatusFilter());
        }
        return status;
    }

    public void setStatus(ShiftScheduleStatusFilter status) {
        this.status = status;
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

    public LongFilter getWorkShiftId() {
        return workShiftId;
    }

    public Optional<LongFilter> optionalWorkShiftId() {
        return Optional.ofNullable(workShiftId);
    }

    public LongFilter workShiftId() {
        if (workShiftId == null) {
            setWorkShiftId(new LongFilter());
        }
        return workShiftId;
    }

    public void setWorkShiftId(LongFilter workShiftId) {
        this.workShiftId = workShiftId;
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

    public LongFilter getProcessOrderId() {
        return processOrderId;
    }

    public Optional<LongFilter> optionalProcessOrderId() {
        return Optional.ofNullable(processOrderId);
    }

    public LongFilter processOrderId() {
        if (processOrderId == null) {
            setProcessOrderId(new LongFilter());
        }
        return processOrderId;
    }

    public void setProcessOrderId(LongFilter processOrderId) {
        this.processOrderId = processOrderId;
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
        final ProductionShiftScheduleCriteria that = (ProductionShiftScheduleCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(scheduleCode, that.scheduleCode) &&
            Objects.equals(workDate, that.workDate) &&
            Objects.equals(plannedStart, that.plannedStart) &&
            Objects.equals(plannedEnd, that.plannedEnd) &&
            Objects.equals(plannedQuantity, that.plannedQuantity) &&
            Objects.equals(status, that.status) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(workShiftId, that.workShiftId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(processOrderId, that.processOrderId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            scheduleCode,
            workDate,
            plannedStart,
            plannedEnd,
            plannedQuantity,
            status,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            workShiftId,
            plantSectionId,
            processOrderId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductionShiftScheduleCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalScheduleCode().map(f -> "scheduleCode=" + f + ", ").orElse("") +
            optionalWorkDate().map(f -> "workDate=" + f + ", ").orElse("") +
            optionalPlannedStart().map(f -> "plannedStart=" + f + ", ").orElse("") +
            optionalPlannedEnd().map(f -> "plannedEnd=" + f + ", ").orElse("") +
            optionalPlannedQuantity().map(f -> "plannedQuantity=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalWorkShiftId().map(f -> "workShiftId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalProcessOrderId().map(f -> "processOrderId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.WaterConsumption} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.WaterConsumptionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /water-consumptions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WaterConsumptionCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ConsumptionRecordQuality
     */
    public static class ConsumptionRecordQualityFilter extends Filter<ConsumptionRecordQuality> {

        public ConsumptionRecordQualityFilter() {}

        public ConsumptionRecordQualityFilter(ConsumptionRecordQualityFilter filter) {
            super(filter);
        }

        @Override
        public ConsumptionRecordQualityFilter copy() {
            return new ConsumptionRecordQualityFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private ZonedDateTimeFilter dataRecordTime;

    private ZonedDateTimeFilter periodStart;

    private ZonedDateTimeFilter periodEnd;

    private BigDecimalFilter previousReading;

    private BigDecimalFilter currentReading;

    private BigDecimalFilter consumptionM3;

    private ConsumptionRecordQualityFilter recordQuality;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter meterId;

    private LongFilter unitId;

    private Boolean distinct;

    public WaterConsumptionCriteria() {}

    public WaterConsumptionCriteria(WaterConsumptionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.dataRecordTime = other.optionalDataRecordTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(ZonedDateTimeFilter::copy).orElse(null);
        this.previousReading = other.optionalPreviousReading().map(BigDecimalFilter::copy).orElse(null);
        this.currentReading = other.optionalCurrentReading().map(BigDecimalFilter::copy).orElse(null);
        this.consumptionM3 = other.optionalConsumptionM3().map(BigDecimalFilter::copy).orElse(null);
        this.recordQuality = other.optionalRecordQuality().map(ConsumptionRecordQualityFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.meterId = other.optionalMeterId().map(LongFilter::copy).orElse(null);
        this.unitId = other.optionalUnitId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WaterConsumptionCriteria copy() {
        return new WaterConsumptionCriteria(this);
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

    public ZonedDateTimeFilter getDataRecordTime() {
        return dataRecordTime;
    }

    public Optional<ZonedDateTimeFilter> optionalDataRecordTime() {
        return Optional.ofNullable(dataRecordTime);
    }

    public ZonedDateTimeFilter dataRecordTime() {
        if (dataRecordTime == null) {
            setDataRecordTime(new ZonedDateTimeFilter());
        }
        return dataRecordTime;
    }

    public void setDataRecordTime(ZonedDateTimeFilter dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public ZonedDateTimeFilter getPeriodStart() {
        return periodStart;
    }

    public Optional<ZonedDateTimeFilter> optionalPeriodStart() {
        return Optional.ofNullable(periodStart);
    }

    public ZonedDateTimeFilter periodStart() {
        if (periodStart == null) {
            setPeriodStart(new ZonedDateTimeFilter());
        }
        return periodStart;
    }

    public void setPeriodStart(ZonedDateTimeFilter periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTimeFilter getPeriodEnd() {
        return periodEnd;
    }

    public Optional<ZonedDateTimeFilter> optionalPeriodEnd() {
        return Optional.ofNullable(periodEnd);
    }

    public ZonedDateTimeFilter periodEnd() {
        if (periodEnd == null) {
            setPeriodEnd(new ZonedDateTimeFilter());
        }
        return periodEnd;
    }

    public void setPeriodEnd(ZonedDateTimeFilter periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimalFilter getPreviousReading() {
        return previousReading;
    }

    public Optional<BigDecimalFilter> optionalPreviousReading() {
        return Optional.ofNullable(previousReading);
    }

    public BigDecimalFilter previousReading() {
        if (previousReading == null) {
            setPreviousReading(new BigDecimalFilter());
        }
        return previousReading;
    }

    public void setPreviousReading(BigDecimalFilter previousReading) {
        this.previousReading = previousReading;
    }

    public BigDecimalFilter getCurrentReading() {
        return currentReading;
    }

    public Optional<BigDecimalFilter> optionalCurrentReading() {
        return Optional.ofNullable(currentReading);
    }

    public BigDecimalFilter currentReading() {
        if (currentReading == null) {
            setCurrentReading(new BigDecimalFilter());
        }
        return currentReading;
    }

    public void setCurrentReading(BigDecimalFilter currentReading) {
        this.currentReading = currentReading;
    }

    public BigDecimalFilter getConsumptionM3() {
        return consumptionM3;
    }

    public Optional<BigDecimalFilter> optionalConsumptionM3() {
        return Optional.ofNullable(consumptionM3);
    }

    public BigDecimalFilter consumptionM3() {
        if (consumptionM3 == null) {
            setConsumptionM3(new BigDecimalFilter());
        }
        return consumptionM3;
    }

    public void setConsumptionM3(BigDecimalFilter consumptionM3) {
        this.consumptionM3 = consumptionM3;
    }

    public ConsumptionRecordQualityFilter getRecordQuality() {
        return recordQuality;
    }

    public Optional<ConsumptionRecordQualityFilter> optionalRecordQuality() {
        return Optional.ofNullable(recordQuality);
    }

    public ConsumptionRecordQualityFilter recordQuality() {
        if (recordQuality == null) {
            setRecordQuality(new ConsumptionRecordQualityFilter());
        }
        return recordQuality;
    }

    public void setRecordQuality(ConsumptionRecordQualityFilter recordQuality) {
        this.recordQuality = recordQuality;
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

    public LongFilter getMeterId() {
        return meterId;
    }

    public Optional<LongFilter> optionalMeterId() {
        return Optional.ofNullable(meterId);
    }

    public LongFilter meterId() {
        if (meterId == null) {
            setMeterId(new LongFilter());
        }
        return meterId;
    }

    public void setMeterId(LongFilter meterId) {
        this.meterId = meterId;
    }

    public LongFilter getUnitId() {
        return unitId;
    }

    public Optional<LongFilter> optionalUnitId() {
        return Optional.ofNullable(unitId);
    }

    public LongFilter unitId() {
        if (unitId == null) {
            setUnitId(new LongFilter());
        }
        return unitId;
    }

    public void setUnitId(LongFilter unitId) {
        this.unitId = unitId;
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
        final WaterConsumptionCriteria that = (WaterConsumptionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(dataRecordTime, that.dataRecordTime) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(previousReading, that.previousReading) &&
            Objects.equals(currentReading, that.currentReading) &&
            Objects.equals(consumptionM3, that.consumptionM3) &&
            Objects.equals(recordQuality, that.recordQuality) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(meterId, that.meterId) &&
            Objects.equals(unitId, that.unitId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            dataRecordTime,
            periodStart,
            periodEnd,
            previousReading,
            currentReading,
            consumptionM3,
            recordQuality,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            meterId,
            unitId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WaterConsumptionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDataRecordTime().map(f -> "dataRecordTime=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalPreviousReading().map(f -> "previousReading=" + f + ", ").orElse("") +
            optionalCurrentReading().map(f -> "currentReading=" + f + ", ").orElse("") +
            optionalConsumptionM3().map(f -> "consumptionM3=" + f + ", ").orElse("") +
            optionalRecordQuality().map(f -> "recordQuality=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMeterId().map(f -> "meterId=" + f + ", ").orElse("") +
            optionalUnitId().map(f -> "unitId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

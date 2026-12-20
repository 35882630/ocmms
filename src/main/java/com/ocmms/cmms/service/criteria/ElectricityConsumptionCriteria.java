package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
import com.ocmms.cmms.domain.enumeration.ElectricityType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ElectricityConsumption} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ElectricityConsumptionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /electricity-consumptions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ElectricityConsumptionCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ElectricityType
     */
    public static class ElectricityTypeFilter extends Filter<ElectricityType> {

        public ElectricityTypeFilter() {}

        public ElectricityTypeFilter(ElectricityTypeFilter filter) {
            super(filter);
        }

        @Override
        public ElectricityTypeFilter copy() {
            return new ElectricityTypeFilter(this);
        }
    }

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

    private BigDecimalFilter resultValue;

    private StringFilter memo;

    private ElectricityTypeFilter electricityType;

    private ZonedDateTimeFilter periodStart;

    private ZonedDateTimeFilter periodEnd;

    private BigDecimalFilter previousReading;

    private BigDecimalFilter currentReading;

    private BigDecimalFilter consumptionKwh;

    private ConsumptionRecordQualityFilter recordQuality;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter meterId;

    private LongFilter plantSectionId;

    private LongFilter uomId;

    private LongFilter dashboardSubTopicId;

    private Boolean distinct;

    public ElectricityConsumptionCriteria() {}

    public ElectricityConsumptionCriteria(ElectricityConsumptionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.dataRecordTime = other.optionalDataRecordTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.resultValue = other.optionalResultValue().map(BigDecimalFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.electricityType = other.optionalElectricityType().map(ElectricityTypeFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(ZonedDateTimeFilter::copy).orElse(null);
        this.previousReading = other.optionalPreviousReading().map(BigDecimalFilter::copy).orElse(null);
        this.currentReading = other.optionalCurrentReading().map(BigDecimalFilter::copy).orElse(null);
        this.consumptionKwh = other.optionalConsumptionKwh().map(BigDecimalFilter::copy).orElse(null);
        this.recordQuality = other.optionalRecordQuality().map(ConsumptionRecordQualityFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.meterId = other.optionalMeterId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.uomId = other.optionalUomId().map(LongFilter::copy).orElse(null);
        this.dashboardSubTopicId = other.optionalDashboardSubTopicId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ElectricityConsumptionCriteria copy() {
        return new ElectricityConsumptionCriteria(this);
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

    public BigDecimalFilter getResultValue() {
        return resultValue;
    }

    public Optional<BigDecimalFilter> optionalResultValue() {
        return Optional.ofNullable(resultValue);
    }

    public BigDecimalFilter resultValue() {
        if (resultValue == null) {
            setResultValue(new BigDecimalFilter());
        }
        return resultValue;
    }

    public void setResultValue(BigDecimalFilter resultValue) {
        this.resultValue = resultValue;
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

    public ElectricityTypeFilter getElectricityType() {
        return electricityType;
    }

    public Optional<ElectricityTypeFilter> optionalElectricityType() {
        return Optional.ofNullable(electricityType);
    }

    public ElectricityTypeFilter electricityType() {
        if (electricityType == null) {
            setElectricityType(new ElectricityTypeFilter());
        }
        return electricityType;
    }

    public void setElectricityType(ElectricityTypeFilter electricityType) {
        this.electricityType = electricityType;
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

    public BigDecimalFilter getConsumptionKwh() {
        return consumptionKwh;
    }

    public Optional<BigDecimalFilter> optionalConsumptionKwh() {
        return Optional.ofNullable(consumptionKwh);
    }

    public BigDecimalFilter consumptionKwh() {
        if (consumptionKwh == null) {
            setConsumptionKwh(new BigDecimalFilter());
        }
        return consumptionKwh;
    }

    public void setConsumptionKwh(BigDecimalFilter consumptionKwh) {
        this.consumptionKwh = consumptionKwh;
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

    public LongFilter getUomId() {
        return uomId;
    }

    public Optional<LongFilter> optionalUomId() {
        return Optional.ofNullable(uomId);
    }

    public LongFilter uomId() {
        if (uomId == null) {
            setUomId(new LongFilter());
        }
        return uomId;
    }

    public void setUomId(LongFilter uomId) {
        this.uomId = uomId;
    }

    public LongFilter getDashboardSubTopicId() {
        return dashboardSubTopicId;
    }

    public Optional<LongFilter> optionalDashboardSubTopicId() {
        return Optional.ofNullable(dashboardSubTopicId);
    }

    public LongFilter dashboardSubTopicId() {
        if (dashboardSubTopicId == null) {
            setDashboardSubTopicId(new LongFilter());
        }
        return dashboardSubTopicId;
    }

    public void setDashboardSubTopicId(LongFilter dashboardSubTopicId) {
        this.dashboardSubTopicId = dashboardSubTopicId;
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
        final ElectricityConsumptionCriteria that = (ElectricityConsumptionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(dataRecordTime, that.dataRecordTime) &&
            Objects.equals(resultValue, that.resultValue) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(electricityType, that.electricityType) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(previousReading, that.previousReading) &&
            Objects.equals(currentReading, that.currentReading) &&
            Objects.equals(consumptionKwh, that.consumptionKwh) &&
            Objects.equals(recordQuality, that.recordQuality) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(meterId, that.meterId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(uomId, that.uomId) &&
            Objects.equals(dashboardSubTopicId, that.dashboardSubTopicId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            dataRecordTime,
            resultValue,
            memo,
            electricityType,
            periodStart,
            periodEnd,
            previousReading,
            currentReading,
            consumptionKwh,
            recordQuality,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            meterId,
            plantSectionId,
            uomId,
            dashboardSubTopicId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ElectricityConsumptionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDataRecordTime().map(f -> "dataRecordTime=" + f + ", ").orElse("") +
            optionalResultValue().map(f -> "resultValue=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalElectricityType().map(f -> "electricityType=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalPreviousReading().map(f -> "previousReading=" + f + ", ").orElse("") +
            optionalCurrentReading().map(f -> "currentReading=" + f + ", ").orElse("") +
            optionalConsumptionKwh().map(f -> "consumptionKwh=" + f + ", ").orElse("") +
            optionalRecordQuality().map(f -> "recordQuality=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMeterId().map(f -> "meterId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalUomId().map(f -> "uomId=" + f + ", ").orElse("") +
            optionalDashboardSubTopicId().map(f -> "dashboardSubTopicId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

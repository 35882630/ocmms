package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.SolarGenerationPeriod;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SolarGenerationHistory} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SolarGenerationHistoryResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /solar-generation-histories?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarGenerationHistoryCriteria implements Serializable, Criteria {

    /**
     * Class for filtering SolarGenerationPeriod
     */
    public static class SolarGenerationPeriodFilter extends Filter<SolarGenerationPeriod> {

        public SolarGenerationPeriodFilter() {}

        public SolarGenerationPeriodFilter(SolarGenerationPeriodFilter filter) {
            super(filter);
        }

        @Override
        public SolarGenerationPeriodFilter copy() {
            return new SolarGenerationPeriodFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private SolarGenerationPeriodFilter periodType;

    private ZonedDateTimeFilter periodStart;

    private ZonedDateTimeFilter periodEnd;

    private BigDecimalFilter energyKwh;

    private BigDecimalFilter maxPowerKw;

    private BigDecimalFilter averagePowerKw;

    private BigDecimalFilter installedDcCapacityKwSnapshot;

    private BigDecimalFilter specificYieldKwhPerKw;

    private BigDecimalFilter performanceRatioPct;

    private BigDecimalFilter availabilityPct;

    private IntegerFilter faultCount;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter inverterId;

    private Boolean distinct;

    public SolarGenerationHistoryCriteria() {}

    public SolarGenerationHistoryCriteria(SolarGenerationHistoryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.periodType = other.optionalPeriodType().map(SolarGenerationPeriodFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(ZonedDateTimeFilter::copy).orElse(null);
        this.energyKwh = other.optionalEnergyKwh().map(BigDecimalFilter::copy).orElse(null);
        this.maxPowerKw = other.optionalMaxPowerKw().map(BigDecimalFilter::copy).orElse(null);
        this.averagePowerKw = other.optionalAveragePowerKw().map(BigDecimalFilter::copy).orElse(null);
        this.installedDcCapacityKwSnapshot = other.optionalInstalledDcCapacityKwSnapshot().map(BigDecimalFilter::copy).orElse(null);
        this.specificYieldKwhPerKw = other.optionalSpecificYieldKwhPerKw().map(BigDecimalFilter::copy).orElse(null);
        this.performanceRatioPct = other.optionalPerformanceRatioPct().map(BigDecimalFilter::copy).orElse(null);
        this.availabilityPct = other.optionalAvailabilityPct().map(BigDecimalFilter::copy).orElse(null);
        this.faultCount = other.optionalFaultCount().map(IntegerFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.inverterId = other.optionalInverterId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SolarGenerationHistoryCriteria copy() {
        return new SolarGenerationHistoryCriteria(this);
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

    public SolarGenerationPeriodFilter getPeriodType() {
        return periodType;
    }

    public Optional<SolarGenerationPeriodFilter> optionalPeriodType() {
        return Optional.ofNullable(periodType);
    }

    public SolarGenerationPeriodFilter periodType() {
        if (periodType == null) {
            setPeriodType(new SolarGenerationPeriodFilter());
        }
        return periodType;
    }

    public void setPeriodType(SolarGenerationPeriodFilter periodType) {
        this.periodType = periodType;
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

    public BigDecimalFilter getEnergyKwh() {
        return energyKwh;
    }

    public Optional<BigDecimalFilter> optionalEnergyKwh() {
        return Optional.ofNullable(energyKwh);
    }

    public BigDecimalFilter energyKwh() {
        if (energyKwh == null) {
            setEnergyKwh(new BigDecimalFilter());
        }
        return energyKwh;
    }

    public void setEnergyKwh(BigDecimalFilter energyKwh) {
        this.energyKwh = energyKwh;
    }

    public BigDecimalFilter getMaxPowerKw() {
        return maxPowerKw;
    }

    public Optional<BigDecimalFilter> optionalMaxPowerKw() {
        return Optional.ofNullable(maxPowerKw);
    }

    public BigDecimalFilter maxPowerKw() {
        if (maxPowerKw == null) {
            setMaxPowerKw(new BigDecimalFilter());
        }
        return maxPowerKw;
    }

    public void setMaxPowerKw(BigDecimalFilter maxPowerKw) {
        this.maxPowerKw = maxPowerKw;
    }

    public BigDecimalFilter getAveragePowerKw() {
        return averagePowerKw;
    }

    public Optional<BigDecimalFilter> optionalAveragePowerKw() {
        return Optional.ofNullable(averagePowerKw);
    }

    public BigDecimalFilter averagePowerKw() {
        if (averagePowerKw == null) {
            setAveragePowerKw(new BigDecimalFilter());
        }
        return averagePowerKw;
    }

    public void setAveragePowerKw(BigDecimalFilter averagePowerKw) {
        this.averagePowerKw = averagePowerKw;
    }

    public BigDecimalFilter getInstalledDcCapacityKwSnapshot() {
        return installedDcCapacityKwSnapshot;
    }

    public Optional<BigDecimalFilter> optionalInstalledDcCapacityKwSnapshot() {
        return Optional.ofNullable(installedDcCapacityKwSnapshot);
    }

    public BigDecimalFilter installedDcCapacityKwSnapshot() {
        if (installedDcCapacityKwSnapshot == null) {
            setInstalledDcCapacityKwSnapshot(new BigDecimalFilter());
        }
        return installedDcCapacityKwSnapshot;
    }

    public void setInstalledDcCapacityKwSnapshot(BigDecimalFilter installedDcCapacityKwSnapshot) {
        this.installedDcCapacityKwSnapshot = installedDcCapacityKwSnapshot;
    }

    public BigDecimalFilter getSpecificYieldKwhPerKw() {
        return specificYieldKwhPerKw;
    }

    public Optional<BigDecimalFilter> optionalSpecificYieldKwhPerKw() {
        return Optional.ofNullable(specificYieldKwhPerKw);
    }

    public BigDecimalFilter specificYieldKwhPerKw() {
        if (specificYieldKwhPerKw == null) {
            setSpecificYieldKwhPerKw(new BigDecimalFilter());
        }
        return specificYieldKwhPerKw;
    }

    public void setSpecificYieldKwhPerKw(BigDecimalFilter specificYieldKwhPerKw) {
        this.specificYieldKwhPerKw = specificYieldKwhPerKw;
    }

    public BigDecimalFilter getPerformanceRatioPct() {
        return performanceRatioPct;
    }

    public Optional<BigDecimalFilter> optionalPerformanceRatioPct() {
        return Optional.ofNullable(performanceRatioPct);
    }

    public BigDecimalFilter performanceRatioPct() {
        if (performanceRatioPct == null) {
            setPerformanceRatioPct(new BigDecimalFilter());
        }
        return performanceRatioPct;
    }

    public void setPerformanceRatioPct(BigDecimalFilter performanceRatioPct) {
        this.performanceRatioPct = performanceRatioPct;
    }

    public BigDecimalFilter getAvailabilityPct() {
        return availabilityPct;
    }

    public Optional<BigDecimalFilter> optionalAvailabilityPct() {
        return Optional.ofNullable(availabilityPct);
    }

    public BigDecimalFilter availabilityPct() {
        if (availabilityPct == null) {
            setAvailabilityPct(new BigDecimalFilter());
        }
        return availabilityPct;
    }

    public void setAvailabilityPct(BigDecimalFilter availabilityPct) {
        this.availabilityPct = availabilityPct;
    }

    public IntegerFilter getFaultCount() {
        return faultCount;
    }

    public Optional<IntegerFilter> optionalFaultCount() {
        return Optional.ofNullable(faultCount);
    }

    public IntegerFilter faultCount() {
        if (faultCount == null) {
            setFaultCount(new IntegerFilter());
        }
        return faultCount;
    }

    public void setFaultCount(IntegerFilter faultCount) {
        this.faultCount = faultCount;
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

    public LongFilter getInverterId() {
        return inverterId;
    }

    public Optional<LongFilter> optionalInverterId() {
        return Optional.ofNullable(inverterId);
    }

    public LongFilter inverterId() {
        if (inverterId == null) {
            setInverterId(new LongFilter());
        }
        return inverterId;
    }

    public void setInverterId(LongFilter inverterId) {
        this.inverterId = inverterId;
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
        final SolarGenerationHistoryCriteria that = (SolarGenerationHistoryCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(periodType, that.periodType) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(energyKwh, that.energyKwh) &&
            Objects.equals(maxPowerKw, that.maxPowerKw) &&
            Objects.equals(averagePowerKw, that.averagePowerKw) &&
            Objects.equals(installedDcCapacityKwSnapshot, that.installedDcCapacityKwSnapshot) &&
            Objects.equals(specificYieldKwhPerKw, that.specificYieldKwhPerKw) &&
            Objects.equals(performanceRatioPct, that.performanceRatioPct) &&
            Objects.equals(availabilityPct, that.availabilityPct) &&
            Objects.equals(faultCount, that.faultCount) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(inverterId, that.inverterId) &&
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
            energyKwh,
            maxPowerKw,
            averagePowerKw,
            installedDcCapacityKwSnapshot,
            specificYieldKwhPerKw,
            performanceRatioPct,
            availabilityPct,
            faultCount,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            inverterId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarGenerationHistoryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalPeriodType().map(f -> "periodType=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalEnergyKwh().map(f -> "energyKwh=" + f + ", ").orElse("") +
            optionalMaxPowerKw().map(f -> "maxPowerKw=" + f + ", ").orElse("") +
            optionalAveragePowerKw().map(f -> "averagePowerKw=" + f + ", ").orElse("") +
            optionalInstalledDcCapacityKwSnapshot().map(f -> "installedDcCapacityKwSnapshot=" + f + ", ").orElse("") +
            optionalSpecificYieldKwhPerKw().map(f -> "specificYieldKwhPerKw=" + f + ", ").orElse("") +
            optionalPerformanceRatioPct().map(f -> "performanceRatioPct=" + f + ", ").orElse("") +
            optionalAvailabilityPct().map(f -> "availabilityPct=" + f + ", ").orElse("") +
            optionalFaultCount().map(f -> "faultCount=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalInverterId().map(f -> "inverterId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

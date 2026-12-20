package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WaterConsumption} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WaterConsumptionDTO implements Serializable {

    private Long id;

    @NotNull
    private ZonedDateTime dataRecordTime;

    @NotNull
    private ZonedDateTime periodStart;

    @NotNull
    private ZonedDateTime periodEnd;

    private BigDecimal previousReading;

    private BigDecimal currentReading;

    @NotNull
    private BigDecimal consumptionM3;

    @NotNull
    private ConsumptionRecordQuality recordQuality;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private UtilityMeterDTO meter;

    @NotNull
    private UnitOfMeasureDTO unit;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return dataRecordTime;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public ZonedDateTime getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getPreviousReading() {
        return previousReading;
    }

    public void setPreviousReading(BigDecimal previousReading) {
        this.previousReading = previousReading;
    }

    public BigDecimal getCurrentReading() {
        return currentReading;
    }

    public void setCurrentReading(BigDecimal currentReading) {
        this.currentReading = currentReading;
    }

    public BigDecimal getConsumptionM3() {
        return consumptionM3;
    }

    public void setConsumptionM3(BigDecimal consumptionM3) {
        this.consumptionM3 = consumptionM3;
    }

    public ConsumptionRecordQuality getRecordQuality() {
        return recordQuality;
    }

    public void setRecordQuality(ConsumptionRecordQuality recordQuality) {
        this.recordQuality = recordQuality;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public UtilityMeterDTO getMeter() {
        return meter;
    }

    public void setMeter(UtilityMeterDTO meter) {
        this.meter = meter;
    }

    public UnitOfMeasureDTO getUnit() {
        return unit;
    }

    public void setUnit(UnitOfMeasureDTO unit) {
        this.unit = unit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WaterConsumptionDTO)) {
            return false;
        }

        WaterConsumptionDTO waterConsumptionDTO = (WaterConsumptionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, waterConsumptionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WaterConsumptionDTO{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", previousReading=" + getPreviousReading() +
            ", currentReading=" + getCurrentReading() +
            ", consumptionM3=" + getConsumptionM3() +
            ", recordQuality='" + getRecordQuality() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", meter=" + getMeter() +
            ", unit=" + getUnit() +
            "}";
    }
}

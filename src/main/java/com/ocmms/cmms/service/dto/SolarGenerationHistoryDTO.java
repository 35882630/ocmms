package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.SolarGenerationPeriod;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarGenerationHistory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarGenerationHistoryDTO implements Serializable {

    private Long id;

    @NotNull
    private SolarGenerationPeriod periodType;

    @NotNull
    private ZonedDateTime periodStart;

    @NotNull
    private ZonedDateTime periodEnd;

    @NotNull
    private BigDecimal energyKwh;

    private BigDecimal maxPowerKw;

    private BigDecimal averagePowerKw;

    private BigDecimal installedDcCapacityKwSnapshot;

    private BigDecimal specificYieldKwhPerKw;

    private BigDecimal performanceRatioPct;

    private BigDecimal availabilityPct;

    private Integer faultCount;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private SolarInverterDTO inverter;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SolarGenerationPeriod getPeriodType() {
        return periodType;
    }

    public void setPeriodType(SolarGenerationPeriod periodType) {
        this.periodType = periodType;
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

    public BigDecimal getEnergyKwh() {
        return energyKwh;
    }

    public void setEnergyKwh(BigDecimal energyKwh) {
        this.energyKwh = energyKwh;
    }

    public BigDecimal getMaxPowerKw() {
        return maxPowerKw;
    }

    public void setMaxPowerKw(BigDecimal maxPowerKw) {
        this.maxPowerKw = maxPowerKw;
    }

    public BigDecimal getAveragePowerKw() {
        return averagePowerKw;
    }

    public void setAveragePowerKw(BigDecimal averagePowerKw) {
        this.averagePowerKw = averagePowerKw;
    }

    public BigDecimal getInstalledDcCapacityKwSnapshot() {
        return installedDcCapacityKwSnapshot;
    }

    public void setInstalledDcCapacityKwSnapshot(BigDecimal installedDcCapacityKwSnapshot) {
        this.installedDcCapacityKwSnapshot = installedDcCapacityKwSnapshot;
    }

    public BigDecimal getSpecificYieldKwhPerKw() {
        return specificYieldKwhPerKw;
    }

    public void setSpecificYieldKwhPerKw(BigDecimal specificYieldKwhPerKw) {
        this.specificYieldKwhPerKw = specificYieldKwhPerKw;
    }

    public BigDecimal getPerformanceRatioPct() {
        return performanceRatioPct;
    }

    public void setPerformanceRatioPct(BigDecimal performanceRatioPct) {
        this.performanceRatioPct = performanceRatioPct;
    }

    public BigDecimal getAvailabilityPct() {
        return availabilityPct;
    }

    public void setAvailabilityPct(BigDecimal availabilityPct) {
        this.availabilityPct = availabilityPct;
    }

    public Integer getFaultCount() {
        return faultCount;
    }

    public void setFaultCount(Integer faultCount) {
        this.faultCount = faultCount;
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

    public SolarInverterDTO getInverter() {
        return inverter;
    }

    public void setInverter(SolarInverterDTO inverter) {
        this.inverter = inverter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarGenerationHistoryDTO)) {
            return false;
        }

        SolarGenerationHistoryDTO solarGenerationHistoryDTO = (SolarGenerationHistoryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarGenerationHistoryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarGenerationHistoryDTO{" +
            "id=" + getId() +
            ", periodType='" + getPeriodType() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", energyKwh=" + getEnergyKwh() +
            ", maxPowerKw=" + getMaxPowerKw() +
            ", averagePowerKw=" + getAveragePowerKw() +
            ", installedDcCapacityKwSnapshot=" + getInstalledDcCapacityKwSnapshot() +
            ", specificYieldKwhPerKw=" + getSpecificYieldKwhPerKw() +
            ", performanceRatioPct=" + getPerformanceRatioPct() +
            ", availabilityPct=" + getAvailabilityPct() +
            ", faultCount=" + getFaultCount() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", inverter=" + getInverter() +
            "}";
    }
}

package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.SolarCommunicationStatus;
import com.ocmms.cmms.domain.enumeration.SolarOperationState;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarInverterRealtimeData} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarInverterRealtimeDataDTO implements Serializable {

    private Long id;

    @NotNull
    private ZonedDateTime sampledAt;

    @NotNull
    private ZonedDateTime receivedAt;

    private BigDecimal dcPowerKw;

    private BigDecimal acPowerKw;

    private BigDecimal dailyEnergyKwh;

    private BigDecimal totalEnergyKwh;

    private BigDecimal irradianceWm2;

    private BigDecimal moduleTemperatureC;

    private BigDecimal ambientTemperatureC;

    private BigDecimal gridVoltageV;

    private BigDecimal gridFrequencyHz;

    private BigDecimal powerFactor;

    private BigDecimal conversionEfficiencyPct;

    private BigDecimal performanceRatioPct;

    private BigDecimal installedDcCapacityKwSnapshot;

    @NotNull
    private SolarOperationState operationState;

    @NotNull
    private SolarCommunicationStatus communicationStatus;

    private String faultCode;

    private String dataQuality;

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

    public ZonedDateTime getSampledAt() {
        return sampledAt;
    }

    public void setSampledAt(ZonedDateTime sampledAt) {
        this.sampledAt = sampledAt;
    }

    public ZonedDateTime getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(ZonedDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }

    public BigDecimal getDcPowerKw() {
        return dcPowerKw;
    }

    public void setDcPowerKw(BigDecimal dcPowerKw) {
        this.dcPowerKw = dcPowerKw;
    }

    public BigDecimal getAcPowerKw() {
        return acPowerKw;
    }

    public void setAcPowerKw(BigDecimal acPowerKw) {
        this.acPowerKw = acPowerKw;
    }

    public BigDecimal getDailyEnergyKwh() {
        return dailyEnergyKwh;
    }

    public void setDailyEnergyKwh(BigDecimal dailyEnergyKwh) {
        this.dailyEnergyKwh = dailyEnergyKwh;
    }

    public BigDecimal getTotalEnergyKwh() {
        return totalEnergyKwh;
    }

    public void setTotalEnergyKwh(BigDecimal totalEnergyKwh) {
        this.totalEnergyKwh = totalEnergyKwh;
    }

    public BigDecimal getIrradianceWm2() {
        return irradianceWm2;
    }

    public void setIrradianceWm2(BigDecimal irradianceWm2) {
        this.irradianceWm2 = irradianceWm2;
    }

    public BigDecimal getModuleTemperatureC() {
        return moduleTemperatureC;
    }

    public void setModuleTemperatureC(BigDecimal moduleTemperatureC) {
        this.moduleTemperatureC = moduleTemperatureC;
    }

    public BigDecimal getAmbientTemperatureC() {
        return ambientTemperatureC;
    }

    public void setAmbientTemperatureC(BigDecimal ambientTemperatureC) {
        this.ambientTemperatureC = ambientTemperatureC;
    }

    public BigDecimal getGridVoltageV() {
        return gridVoltageV;
    }

    public void setGridVoltageV(BigDecimal gridVoltageV) {
        this.gridVoltageV = gridVoltageV;
    }

    public BigDecimal getGridFrequencyHz() {
        return gridFrequencyHz;
    }

    public void setGridFrequencyHz(BigDecimal gridFrequencyHz) {
        this.gridFrequencyHz = gridFrequencyHz;
    }

    public BigDecimal getPowerFactor() {
        return powerFactor;
    }

    public void setPowerFactor(BigDecimal powerFactor) {
        this.powerFactor = powerFactor;
    }

    public BigDecimal getConversionEfficiencyPct() {
        return conversionEfficiencyPct;
    }

    public void setConversionEfficiencyPct(BigDecimal conversionEfficiencyPct) {
        this.conversionEfficiencyPct = conversionEfficiencyPct;
    }

    public BigDecimal getPerformanceRatioPct() {
        return performanceRatioPct;
    }

    public void setPerformanceRatioPct(BigDecimal performanceRatioPct) {
        this.performanceRatioPct = performanceRatioPct;
    }

    public BigDecimal getInstalledDcCapacityKwSnapshot() {
        return installedDcCapacityKwSnapshot;
    }

    public void setInstalledDcCapacityKwSnapshot(BigDecimal installedDcCapacityKwSnapshot) {
        this.installedDcCapacityKwSnapshot = installedDcCapacityKwSnapshot;
    }

    public SolarOperationState getOperationState() {
        return operationState;
    }

    public void setOperationState(SolarOperationState operationState) {
        this.operationState = operationState;
    }

    public SolarCommunicationStatus getCommunicationStatus() {
        return communicationStatus;
    }

    public void setCommunicationStatus(SolarCommunicationStatus communicationStatus) {
        this.communicationStatus = communicationStatus;
    }

    public String getFaultCode() {
        return faultCode;
    }

    public void setFaultCode(String faultCode) {
        this.faultCode = faultCode;
    }

    public String getDataQuality() {
        return dataQuality;
    }

    public void setDataQuality(String dataQuality) {
        this.dataQuality = dataQuality;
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
        if (!(o instanceof SolarInverterRealtimeDataDTO)) {
            return false;
        }

        SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO = (SolarInverterRealtimeDataDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarInverterRealtimeDataDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarInverterRealtimeDataDTO{" +
            "id=" + getId() +
            ", sampledAt='" + getSampledAt() + "'" +
            ", receivedAt='" + getReceivedAt() + "'" +
            ", dcPowerKw=" + getDcPowerKw() +
            ", acPowerKw=" + getAcPowerKw() +
            ", dailyEnergyKwh=" + getDailyEnergyKwh() +
            ", totalEnergyKwh=" + getTotalEnergyKwh() +
            ", irradianceWm2=" + getIrradianceWm2() +
            ", moduleTemperatureC=" + getModuleTemperatureC() +
            ", ambientTemperatureC=" + getAmbientTemperatureC() +
            ", gridVoltageV=" + getGridVoltageV() +
            ", gridFrequencyHz=" + getGridFrequencyHz() +
            ", powerFactor=" + getPowerFactor() +
            ", conversionEfficiencyPct=" + getConversionEfficiencyPct() +
            ", performanceRatioPct=" + getPerformanceRatioPct() +
            ", installedDcCapacityKwSnapshot=" + getInstalledDcCapacityKwSnapshot() +
            ", operationState='" + getOperationState() + "'" +
            ", communicationStatus='" + getCommunicationStatus() + "'" +
            ", faultCode='" + getFaultCode() + "'" +
            ", dataQuality='" + getDataQuality() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", inverter=" + getInverter() +
            "}";
    }
}

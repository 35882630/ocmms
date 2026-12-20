package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.SolarCommunicationStatus;
import com.ocmms.cmms.domain.enumeration.SolarOperationState;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarInverterRealtimeData.
 */
@Entity
@Table(name = "solar_inverter_realtime_data")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarInverterRealtimeData extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "sampled_at", nullable = false)
    private ZonedDateTime sampledAt;

    @NotNull
    @Column(name = "received_at", nullable = false)
    private ZonedDateTime receivedAt;

    @Column(name = "dc_power_kw", precision = 21, scale = 2)
    private BigDecimal dcPowerKw;

    @Column(name = "ac_power_kw", precision = 21, scale = 2)
    private BigDecimal acPowerKw;

    @Column(name = "daily_energy_kwh", precision = 21, scale = 2)
    private BigDecimal dailyEnergyKwh;

    @Column(name = "total_energy_kwh", precision = 21, scale = 2)
    private BigDecimal totalEnergyKwh;

    @Column(name = "irradiance_wm_2", precision = 21, scale = 2)
    private BigDecimal irradianceWm2;

    @Column(name = "module_temperature_c", precision = 21, scale = 2)
    private BigDecimal moduleTemperatureC;

    @Column(name = "ambient_temperature_c", precision = 21, scale = 2)
    private BigDecimal ambientTemperatureC;

    @Column(name = "grid_voltage_v", precision = 21, scale = 2)
    private BigDecimal gridVoltageV;

    @Column(name = "grid_frequency_hz", precision = 21, scale = 2)
    private BigDecimal gridFrequencyHz;

    @Column(name = "power_factor", precision = 21, scale = 2)
    private BigDecimal powerFactor;

    @Column(name = "conversion_efficiency_pct", precision = 21, scale = 2)
    private BigDecimal conversionEfficiencyPct;

    @Column(name = "performance_ratio_pct", precision = 21, scale = 2)
    private BigDecimal performanceRatioPct;

    @Column(name = "installed_dc_capacity_kw_snapshot", precision = 21, scale = 2)
    private BigDecimal installedDcCapacityKwSnapshot;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "operation_state", nullable = false)
    private SolarOperationState operationState;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "communication_status", nullable = false)
    private SolarCommunicationStatus communicationStatus;

    @Column(name = "fault_code")
    private String faultCode;

    @Column(name = "data_quality")
    private String dataQuality;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "station" }, allowSetters = true)
    private SolarInverter inverter;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarInverterRealtimeData id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getSampledAt() {
        return this.sampledAt;
    }

    public SolarInverterRealtimeData sampledAt(ZonedDateTime sampledAt) {
        this.setSampledAt(sampledAt);
        return this;
    }

    public void setSampledAt(ZonedDateTime sampledAt) {
        this.sampledAt = sampledAt;
    }

    public ZonedDateTime getReceivedAt() {
        return this.receivedAt;
    }

    public SolarInverterRealtimeData receivedAt(ZonedDateTime receivedAt) {
        this.setReceivedAt(receivedAt);
        return this;
    }

    public void setReceivedAt(ZonedDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }

    public BigDecimal getDcPowerKw() {
        return this.dcPowerKw;
    }

    public SolarInverterRealtimeData dcPowerKw(BigDecimal dcPowerKw) {
        this.setDcPowerKw(dcPowerKw);
        return this;
    }

    public void setDcPowerKw(BigDecimal dcPowerKw) {
        this.dcPowerKw = dcPowerKw;
    }

    public BigDecimal getAcPowerKw() {
        return this.acPowerKw;
    }

    public SolarInverterRealtimeData acPowerKw(BigDecimal acPowerKw) {
        this.setAcPowerKw(acPowerKw);
        return this;
    }

    public void setAcPowerKw(BigDecimal acPowerKw) {
        this.acPowerKw = acPowerKw;
    }

    public BigDecimal getDailyEnergyKwh() {
        return this.dailyEnergyKwh;
    }

    public SolarInverterRealtimeData dailyEnergyKwh(BigDecimal dailyEnergyKwh) {
        this.setDailyEnergyKwh(dailyEnergyKwh);
        return this;
    }

    public void setDailyEnergyKwh(BigDecimal dailyEnergyKwh) {
        this.dailyEnergyKwh = dailyEnergyKwh;
    }

    public BigDecimal getTotalEnergyKwh() {
        return this.totalEnergyKwh;
    }

    public SolarInverterRealtimeData totalEnergyKwh(BigDecimal totalEnergyKwh) {
        this.setTotalEnergyKwh(totalEnergyKwh);
        return this;
    }

    public void setTotalEnergyKwh(BigDecimal totalEnergyKwh) {
        this.totalEnergyKwh = totalEnergyKwh;
    }

    public BigDecimal getIrradianceWm2() {
        return this.irradianceWm2;
    }

    public SolarInverterRealtimeData irradianceWm2(BigDecimal irradianceWm2) {
        this.setIrradianceWm2(irradianceWm2);
        return this;
    }

    public void setIrradianceWm2(BigDecimal irradianceWm2) {
        this.irradianceWm2 = irradianceWm2;
    }

    public BigDecimal getModuleTemperatureC() {
        return this.moduleTemperatureC;
    }

    public SolarInverterRealtimeData moduleTemperatureC(BigDecimal moduleTemperatureC) {
        this.setModuleTemperatureC(moduleTemperatureC);
        return this;
    }

    public void setModuleTemperatureC(BigDecimal moduleTemperatureC) {
        this.moduleTemperatureC = moduleTemperatureC;
    }

    public BigDecimal getAmbientTemperatureC() {
        return this.ambientTemperatureC;
    }

    public SolarInverterRealtimeData ambientTemperatureC(BigDecimal ambientTemperatureC) {
        this.setAmbientTemperatureC(ambientTemperatureC);
        return this;
    }

    public void setAmbientTemperatureC(BigDecimal ambientTemperatureC) {
        this.ambientTemperatureC = ambientTemperatureC;
    }

    public BigDecimal getGridVoltageV() {
        return this.gridVoltageV;
    }

    public SolarInverterRealtimeData gridVoltageV(BigDecimal gridVoltageV) {
        this.setGridVoltageV(gridVoltageV);
        return this;
    }

    public void setGridVoltageV(BigDecimal gridVoltageV) {
        this.gridVoltageV = gridVoltageV;
    }

    public BigDecimal getGridFrequencyHz() {
        return this.gridFrequencyHz;
    }

    public SolarInverterRealtimeData gridFrequencyHz(BigDecimal gridFrequencyHz) {
        this.setGridFrequencyHz(gridFrequencyHz);
        return this;
    }

    public void setGridFrequencyHz(BigDecimal gridFrequencyHz) {
        this.gridFrequencyHz = gridFrequencyHz;
    }

    public BigDecimal getPowerFactor() {
        return this.powerFactor;
    }

    public SolarInverterRealtimeData powerFactor(BigDecimal powerFactor) {
        this.setPowerFactor(powerFactor);
        return this;
    }

    public void setPowerFactor(BigDecimal powerFactor) {
        this.powerFactor = powerFactor;
    }

    public BigDecimal getConversionEfficiencyPct() {
        return this.conversionEfficiencyPct;
    }

    public SolarInverterRealtimeData conversionEfficiencyPct(BigDecimal conversionEfficiencyPct) {
        this.setConversionEfficiencyPct(conversionEfficiencyPct);
        return this;
    }

    public void setConversionEfficiencyPct(BigDecimal conversionEfficiencyPct) {
        this.conversionEfficiencyPct = conversionEfficiencyPct;
    }

    public BigDecimal getPerformanceRatioPct() {
        return this.performanceRatioPct;
    }

    public SolarInverterRealtimeData performanceRatioPct(BigDecimal performanceRatioPct) {
        this.setPerformanceRatioPct(performanceRatioPct);
        return this;
    }

    public void setPerformanceRatioPct(BigDecimal performanceRatioPct) {
        this.performanceRatioPct = performanceRatioPct;
    }

    public BigDecimal getInstalledDcCapacityKwSnapshot() {
        return this.installedDcCapacityKwSnapshot;
    }

    public SolarInverterRealtimeData installedDcCapacityKwSnapshot(BigDecimal installedDcCapacityKwSnapshot) {
        this.setInstalledDcCapacityKwSnapshot(installedDcCapacityKwSnapshot);
        return this;
    }

    public void setInstalledDcCapacityKwSnapshot(BigDecimal installedDcCapacityKwSnapshot) {
        this.installedDcCapacityKwSnapshot = installedDcCapacityKwSnapshot;
    }

    public SolarOperationState getOperationState() {
        return this.operationState;
    }

    public SolarInverterRealtimeData operationState(SolarOperationState operationState) {
        this.setOperationState(operationState);
        return this;
    }

    public void setOperationState(SolarOperationState operationState) {
        this.operationState = operationState;
    }

    public SolarCommunicationStatus getCommunicationStatus() {
        return this.communicationStatus;
    }

    public SolarInverterRealtimeData communicationStatus(SolarCommunicationStatus communicationStatus) {
        this.setCommunicationStatus(communicationStatus);
        return this;
    }

    public void setCommunicationStatus(SolarCommunicationStatus communicationStatus) {
        this.communicationStatus = communicationStatus;
    }

    public String getFaultCode() {
        return this.faultCode;
    }

    public SolarInverterRealtimeData faultCode(String faultCode) {
        this.setFaultCode(faultCode);
        return this;
    }

    public void setFaultCode(String faultCode) {
        this.faultCode = faultCode;
    }

    public String getDataQuality() {
        return this.dataQuality;
    }

    public SolarInverterRealtimeData dataQuality(String dataQuality) {
        this.setDataQuality(dataQuality);
        return this;
    }

    public void setDataQuality(String dataQuality) {
        this.dataQuality = dataQuality;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarInverterRealtimeData createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarInverterRealtimeData createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarInverterRealtimeData lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarInverterRealtimeData lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public SolarInverterRealtimeData setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public SolarInverter getInverter() {
        return this.inverter;
    }

    public void setInverter(SolarInverter solarInverter) {
        this.inverter = solarInverter;
    }

    public SolarInverterRealtimeData inverter(SolarInverter solarInverter) {
        this.setInverter(solarInverter);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarInverterRealtimeData)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarInverterRealtimeData) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarInverterRealtimeData{" +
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
            "}";
    }
}

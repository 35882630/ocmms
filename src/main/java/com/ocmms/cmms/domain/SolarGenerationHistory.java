package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.SolarGenerationPeriod;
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
 * A SolarGenerationHistory.
 */
@Entity
@Table(name = "solar_generation_history")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarGenerationHistory extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "period_type", nullable = false)
    private SolarGenerationPeriod periodType;

    @NotNull
    @Column(name = "period_start", nullable = false)
    private ZonedDateTime periodStart;

    @NotNull
    @Column(name = "period_end", nullable = false)
    private ZonedDateTime periodEnd;

    @NotNull
    @Column(name = "energy_kwh", precision = 21, scale = 2, nullable = false)
    private BigDecimal energyKwh;

    @Column(name = "max_power_kw", precision = 21, scale = 2)
    private BigDecimal maxPowerKw;

    @Column(name = "average_power_kw", precision = 21, scale = 2)
    private BigDecimal averagePowerKw;

    @Column(name = "installed_dc_capacity_kw_snapshot", precision = 21, scale = 2)
    private BigDecimal installedDcCapacityKwSnapshot;

    @Column(name = "specific_yield_kwh_per_kw", precision = 21, scale = 2)
    private BigDecimal specificYieldKwhPerKw;

    @Column(name = "performance_ratio_pct", precision = 21, scale = 2)
    private BigDecimal performanceRatioPct;

    @Column(name = "availability_pct", precision = 21, scale = 2)
    private BigDecimal availabilityPct;

    @Column(name = "fault_count")
    private Integer faultCount;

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

    public SolarGenerationHistory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SolarGenerationPeriod getPeriodType() {
        return this.periodType;
    }

    public SolarGenerationHistory periodType(SolarGenerationPeriod periodType) {
        this.setPeriodType(periodType);
        return this;
    }

    public void setPeriodType(SolarGenerationPeriod periodType) {
        this.periodType = periodType;
    }

    public ZonedDateTime getPeriodStart() {
        return this.periodStart;
    }

    public SolarGenerationHistory periodStart(ZonedDateTime periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return this.periodEnd;
    }

    public SolarGenerationHistory periodEnd(ZonedDateTime periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getEnergyKwh() {
        return this.energyKwh;
    }

    public SolarGenerationHistory energyKwh(BigDecimal energyKwh) {
        this.setEnergyKwh(energyKwh);
        return this;
    }

    public void setEnergyKwh(BigDecimal energyKwh) {
        this.energyKwh = energyKwh;
    }

    public BigDecimal getMaxPowerKw() {
        return this.maxPowerKw;
    }

    public SolarGenerationHistory maxPowerKw(BigDecimal maxPowerKw) {
        this.setMaxPowerKw(maxPowerKw);
        return this;
    }

    public void setMaxPowerKw(BigDecimal maxPowerKw) {
        this.maxPowerKw = maxPowerKw;
    }

    public BigDecimal getAveragePowerKw() {
        return this.averagePowerKw;
    }

    public SolarGenerationHistory averagePowerKw(BigDecimal averagePowerKw) {
        this.setAveragePowerKw(averagePowerKw);
        return this;
    }

    public void setAveragePowerKw(BigDecimal averagePowerKw) {
        this.averagePowerKw = averagePowerKw;
    }

    public BigDecimal getInstalledDcCapacityKwSnapshot() {
        return this.installedDcCapacityKwSnapshot;
    }

    public SolarGenerationHistory installedDcCapacityKwSnapshot(BigDecimal installedDcCapacityKwSnapshot) {
        this.setInstalledDcCapacityKwSnapshot(installedDcCapacityKwSnapshot);
        return this;
    }

    public void setInstalledDcCapacityKwSnapshot(BigDecimal installedDcCapacityKwSnapshot) {
        this.installedDcCapacityKwSnapshot = installedDcCapacityKwSnapshot;
    }

    public BigDecimal getSpecificYieldKwhPerKw() {
        return this.specificYieldKwhPerKw;
    }

    public SolarGenerationHistory specificYieldKwhPerKw(BigDecimal specificYieldKwhPerKw) {
        this.setSpecificYieldKwhPerKw(specificYieldKwhPerKw);
        return this;
    }

    public void setSpecificYieldKwhPerKw(BigDecimal specificYieldKwhPerKw) {
        this.specificYieldKwhPerKw = specificYieldKwhPerKw;
    }

    public BigDecimal getPerformanceRatioPct() {
        return this.performanceRatioPct;
    }

    public SolarGenerationHistory performanceRatioPct(BigDecimal performanceRatioPct) {
        this.setPerformanceRatioPct(performanceRatioPct);
        return this;
    }

    public void setPerformanceRatioPct(BigDecimal performanceRatioPct) {
        this.performanceRatioPct = performanceRatioPct;
    }

    public BigDecimal getAvailabilityPct() {
        return this.availabilityPct;
    }

    public SolarGenerationHistory availabilityPct(BigDecimal availabilityPct) {
        this.setAvailabilityPct(availabilityPct);
        return this;
    }

    public void setAvailabilityPct(BigDecimal availabilityPct) {
        this.availabilityPct = availabilityPct;
    }

    public Integer getFaultCount() {
        return this.faultCount;
    }

    public SolarGenerationHistory faultCount(Integer faultCount) {
        this.setFaultCount(faultCount);
        return this;
    }

    public void setFaultCount(Integer faultCount) {
        this.faultCount = faultCount;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarGenerationHistory createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarGenerationHistory createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarGenerationHistory lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarGenerationHistory lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarGenerationHistory setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public SolarInverter getInverter() {
        return this.inverter;
    }

    public void setInverter(SolarInverter solarInverter) {
        this.inverter = solarInverter;
    }

    public SolarGenerationHistory inverter(SolarInverter solarInverter) {
        this.setInverter(solarInverter);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarGenerationHistory)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarGenerationHistory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarGenerationHistory{" +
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
            "}";
    }
}

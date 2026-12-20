package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
 * A SolarDcArrayRealtimeData.
 */
@Entity
@Table(name = "solar_dc_array_realtime_data")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarDcArrayRealtimeData extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "sampled_at", nullable = false)
    private ZonedDateTime sampledAt;

    @Column(name = "voltage_v", precision = 21, scale = 2)
    private BigDecimal voltageV;

    @Column(name = "current_a", precision = 21, scale = 2)
    private BigDecimal currentA;

    @Column(name = "power_kw", precision = 21, scale = 2)
    private BigDecimal powerKw;

    @Column(name = "normalized_output_pct", precision = 21, scale = 2)
    private BigDecimal normalizedOutputPct;

    @Column(name = "alarm_code")
    private String alarmCode;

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
    @JsonIgnoreProperties(value = { "inverter", "panelModel" }, allowSetters = true)
    private SolarDcArray dcArray;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarDcArrayRealtimeData id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getSampledAt() {
        return this.sampledAt;
    }

    public SolarDcArrayRealtimeData sampledAt(ZonedDateTime sampledAt) {
        this.setSampledAt(sampledAt);
        return this;
    }

    public void setSampledAt(ZonedDateTime sampledAt) {
        this.sampledAt = sampledAt;
    }

    public BigDecimal getVoltageV() {
        return this.voltageV;
    }

    public SolarDcArrayRealtimeData voltageV(BigDecimal voltageV) {
        this.setVoltageV(voltageV);
        return this;
    }

    public void setVoltageV(BigDecimal voltageV) {
        this.voltageV = voltageV;
    }

    public BigDecimal getCurrentA() {
        return this.currentA;
    }

    public SolarDcArrayRealtimeData currentA(BigDecimal currentA) {
        this.setCurrentA(currentA);
        return this;
    }

    public void setCurrentA(BigDecimal currentA) {
        this.currentA = currentA;
    }

    public BigDecimal getPowerKw() {
        return this.powerKw;
    }

    public SolarDcArrayRealtimeData powerKw(BigDecimal powerKw) {
        this.setPowerKw(powerKw);
        return this;
    }

    public void setPowerKw(BigDecimal powerKw) {
        this.powerKw = powerKw;
    }

    public BigDecimal getNormalizedOutputPct() {
        return this.normalizedOutputPct;
    }

    public SolarDcArrayRealtimeData normalizedOutputPct(BigDecimal normalizedOutputPct) {
        this.setNormalizedOutputPct(normalizedOutputPct);
        return this;
    }

    public void setNormalizedOutputPct(BigDecimal normalizedOutputPct) {
        this.normalizedOutputPct = normalizedOutputPct;
    }

    public String getAlarmCode() {
        return this.alarmCode;
    }

    public SolarDcArrayRealtimeData alarmCode(String alarmCode) {
        this.setAlarmCode(alarmCode);
        return this;
    }

    public void setAlarmCode(String alarmCode) {
        this.alarmCode = alarmCode;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarDcArrayRealtimeData createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarDcArrayRealtimeData createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarDcArrayRealtimeData lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarDcArrayRealtimeData lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarDcArrayRealtimeData setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public SolarDcArray getDcArray() {
        return this.dcArray;
    }

    public void setDcArray(SolarDcArray solarDcArray) {
        this.dcArray = solarDcArray;
    }

    public SolarDcArrayRealtimeData dcArray(SolarDcArray solarDcArray) {
        this.setDcArray(solarDcArray);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarDcArrayRealtimeData)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarDcArrayRealtimeData) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarDcArrayRealtimeData{" +
            "id=" + getId() +
            ", sampledAt='" + getSampledAt() + "'" +
            ", voltageV=" + getVoltageV() +
            ", currentA=" + getCurrentA() +
            ", powerKw=" + getPowerKw() +
            ", normalizedOutputPct=" + getNormalizedOutputPct() +
            ", alarmCode='" + getAlarmCode() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

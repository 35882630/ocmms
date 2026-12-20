package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.SolarInverterStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarInverter.
 */
@Entity
@Table(name = "solar_inverter")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarInverter extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "inverter_code", nullable = false, unique = true)
    private String inverterCode;

    @Column(name = "serial_number", unique = true)
    private String serialNumber;

    @Column(name = "manufacturer")
    private String manufacturer;

    @Column(name = "model")
    private String model;

    @NotNull
    @Column(name = "rated_ac_power_kw", precision = 21, scale = 2, nullable = false)
    private BigDecimal ratedAcPowerKw;

    @Column(name = "max_dc_input_power_kw", precision = 21, scale = 2)
    private BigDecimal maxDcInputPowerKw;

    @Column(name = "rated_efficiency_pct", precision = 21, scale = 2)
    private BigDecimal ratedEfficiencyPct;

    @Column(name = "mppt_count")
    private Integer mpptCount;

    @Column(name = "commissioned_at")
    private LocalDate commissionedAt;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SolarInverterStatus status;

    @Column(name = "last_communication_at")
    private ZonedDateTime lastCommunicationAt;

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
    private SolarPowerStation station;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarInverter id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInverterCode() {
        return this.inverterCode;
    }

    public SolarInverter inverterCode(String inverterCode) {
        this.setInverterCode(inverterCode);
        return this;
    }

    public void setInverterCode(String inverterCode) {
        this.inverterCode = inverterCode;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public SolarInverter serialNumber(String serialNumber) {
        this.setSerialNumber(serialNumber);
        return this;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public SolarInverter manufacturer(String manufacturer) {
        this.setManufacturer(manufacturer);
        return this;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public SolarInverter model(String model) {
        this.setModel(model);
        return this;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getRatedAcPowerKw() {
        return this.ratedAcPowerKw;
    }

    public SolarInverter ratedAcPowerKw(BigDecimal ratedAcPowerKw) {
        this.setRatedAcPowerKw(ratedAcPowerKw);
        return this;
    }

    public void setRatedAcPowerKw(BigDecimal ratedAcPowerKw) {
        this.ratedAcPowerKw = ratedAcPowerKw;
    }

    public BigDecimal getMaxDcInputPowerKw() {
        return this.maxDcInputPowerKw;
    }

    public SolarInverter maxDcInputPowerKw(BigDecimal maxDcInputPowerKw) {
        this.setMaxDcInputPowerKw(maxDcInputPowerKw);
        return this;
    }

    public void setMaxDcInputPowerKw(BigDecimal maxDcInputPowerKw) {
        this.maxDcInputPowerKw = maxDcInputPowerKw;
    }

    public BigDecimal getRatedEfficiencyPct() {
        return this.ratedEfficiencyPct;
    }

    public SolarInverter ratedEfficiencyPct(BigDecimal ratedEfficiencyPct) {
        this.setRatedEfficiencyPct(ratedEfficiencyPct);
        return this;
    }

    public void setRatedEfficiencyPct(BigDecimal ratedEfficiencyPct) {
        this.ratedEfficiencyPct = ratedEfficiencyPct;
    }

    public Integer getMpptCount() {
        return this.mpptCount;
    }

    public SolarInverter mpptCount(Integer mpptCount) {
        this.setMpptCount(mpptCount);
        return this;
    }

    public void setMpptCount(Integer mpptCount) {
        this.mpptCount = mpptCount;
    }

    public LocalDate getCommissionedAt() {
        return this.commissionedAt;
    }

    public SolarInverter commissionedAt(LocalDate commissionedAt) {
        this.setCommissionedAt(commissionedAt);
        return this;
    }

    public void setCommissionedAt(LocalDate commissionedAt) {
        this.commissionedAt = commissionedAt;
    }

    public SolarInverterStatus getStatus() {
        return this.status;
    }

    public SolarInverter status(SolarInverterStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(SolarInverterStatus status) {
        this.status = status;
    }

    public ZonedDateTime getLastCommunicationAt() {
        return this.lastCommunicationAt;
    }

    public SolarInverter lastCommunicationAt(ZonedDateTime lastCommunicationAt) {
        this.setLastCommunicationAt(lastCommunicationAt);
        return this;
    }

    public void setLastCommunicationAt(ZonedDateTime lastCommunicationAt) {
        this.lastCommunicationAt = lastCommunicationAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarInverter createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarInverter createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarInverter lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarInverter lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarInverter setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public SolarPowerStation getStation() {
        return this.station;
    }

    public void setStation(SolarPowerStation solarPowerStation) {
        this.station = solarPowerStation;
    }

    public SolarInverter station(SolarPowerStation solarPowerStation) {
        this.setStation(solarPowerStation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarInverter)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarInverter) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarInverter{" +
            "id=" + getId() +
            ", inverterCode='" + getInverterCode() + "'" +
            ", serialNumber='" + getSerialNumber() + "'" +
            ", manufacturer='" + getManufacturer() + "'" +
            ", model='" + getModel() + "'" +
            ", ratedAcPowerKw=" + getRatedAcPowerKw() +
            ", maxDcInputPowerKw=" + getMaxDcInputPowerKw() +
            ", ratedEfficiencyPct=" + getRatedEfficiencyPct() +
            ", mpptCount=" + getMpptCount() +
            ", commissionedAt='" + getCommissionedAt() + "'" +
            ", status='" + getStatus() + "'" +
            ", lastCommunicationAt='" + getLastCommunicationAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

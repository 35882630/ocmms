package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarDcArray.
 */
@Entity
@Table(name = "solar_dc_array")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarDcArray extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "array_code", nullable = false, unique = true)
    private String arrayCode;

    @NotNull
    @Column(name = "string_count", nullable = false)
    private Integer stringCount;

    @NotNull
    @Column(name = "modules_per_string", nullable = false)
    private Integer modulesPerString;

    @NotNull
    @Column(name = "rated_dc_capacity_kw", precision = 21, scale = 2, nullable = false)
    private BigDecimal ratedDcCapacityKw;

    @Column(name = "azimuth_degrees", precision = 21, scale = 2)
    private BigDecimal azimuthDegrees;

    @Column(name = "tilt_degrees", precision = 21, scale = 2)
    private BigDecimal tiltDegrees;

    @NotNull
    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_to")
    private LocalDate validTo;

    @NotNull
    @Column(name = "active", nullable = false)
    private Boolean active;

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

    @ManyToOne(optional = false)
    @NotNull
    private SolarPanelModel panelModel;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarDcArray id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getArrayCode() {
        return this.arrayCode;
    }

    public SolarDcArray arrayCode(String arrayCode) {
        this.setArrayCode(arrayCode);
        return this;
    }

    public void setArrayCode(String arrayCode) {
        this.arrayCode = arrayCode;
    }

    public Integer getStringCount() {
        return this.stringCount;
    }

    public SolarDcArray stringCount(Integer stringCount) {
        this.setStringCount(stringCount);
        return this;
    }

    public void setStringCount(Integer stringCount) {
        this.stringCount = stringCount;
    }

    public Integer getModulesPerString() {
        return this.modulesPerString;
    }

    public SolarDcArray modulesPerString(Integer modulesPerString) {
        this.setModulesPerString(modulesPerString);
        return this;
    }

    public void setModulesPerString(Integer modulesPerString) {
        this.modulesPerString = modulesPerString;
    }

    public BigDecimal getRatedDcCapacityKw() {
        return this.ratedDcCapacityKw;
    }

    public SolarDcArray ratedDcCapacityKw(BigDecimal ratedDcCapacityKw) {
        this.setRatedDcCapacityKw(ratedDcCapacityKw);
        return this;
    }

    public void setRatedDcCapacityKw(BigDecimal ratedDcCapacityKw) {
        this.ratedDcCapacityKw = ratedDcCapacityKw;
    }

    public BigDecimal getAzimuthDegrees() {
        return this.azimuthDegrees;
    }

    public SolarDcArray azimuthDegrees(BigDecimal azimuthDegrees) {
        this.setAzimuthDegrees(azimuthDegrees);
        return this;
    }

    public void setAzimuthDegrees(BigDecimal azimuthDegrees) {
        this.azimuthDegrees = azimuthDegrees;
    }

    public BigDecimal getTiltDegrees() {
        return this.tiltDegrees;
    }

    public SolarDcArray tiltDegrees(BigDecimal tiltDegrees) {
        this.setTiltDegrees(tiltDegrees);
        return this;
    }

    public void setTiltDegrees(BigDecimal tiltDegrees) {
        this.tiltDegrees = tiltDegrees;
    }

    public LocalDate getValidFrom() {
        return this.validFrom;
    }

    public SolarDcArray validFrom(LocalDate validFrom) {
        this.setValidFrom(validFrom);
        return this;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return this.validTo;
    }

    public SolarDcArray validTo(LocalDate validTo) {
        this.setValidTo(validTo);
        return this;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public Boolean getActive() {
        return this.active;
    }

    public SolarDcArray active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarDcArray createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarDcArray createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarDcArray lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarDcArray lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarDcArray setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public SolarInverter getInverter() {
        return this.inverter;
    }

    public void setInverter(SolarInverter solarInverter) {
        this.inverter = solarInverter;
    }

    public SolarDcArray inverter(SolarInverter solarInverter) {
        this.setInverter(solarInverter);
        return this;
    }

    public SolarPanelModel getPanelModel() {
        return this.panelModel;
    }

    public void setPanelModel(SolarPanelModel solarPanelModel) {
        this.panelModel = solarPanelModel;
    }

    public SolarDcArray panelModel(SolarPanelModel solarPanelModel) {
        this.setPanelModel(solarPanelModel);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarDcArray)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarDcArray) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarDcArray{" +
            "id=" + getId() +
            ", arrayCode='" + getArrayCode() + "'" +
            ", stringCount=" + getStringCount() +
            ", modulesPerString=" + getModulesPerString() +
            ", ratedDcCapacityKw=" + getRatedDcCapacityKw() +
            ", azimuthDegrees=" + getAzimuthDegrees() +
            ", tiltDegrees=" + getTiltDegrees() +
            ", validFrom='" + getValidFrom() + "'" +
            ", validTo='" + getValidTo() + "'" +
            ", active='" + getActive() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.MeterReadingMode;
import com.ocmms.cmms.domain.enumeration.UtilityType;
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
 * A UtilityMeter.
 */
@Entity
@Table(name = "utility_meter")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UtilityMeter extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "meter_code", nullable = false, unique = true)
    private String meterCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "utility_type", nullable = false)
    private UtilityType utilityType;

    @Column(name = "serial_number", unique = true)
    private String serialNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "reading_mode", nullable = false)
    private MeterReadingMode readingMode;

    @NotNull
    @Column(name = "multiplier", precision = 21, scale = 2, nullable = false)
    private BigDecimal multiplier;

    @Column(name = "installation_date")
    private LocalDate installationDate;

    @NotNull
    @Column(name = "active", nullable = false)
    private Boolean active;

    @Column(name = "last_reading_at")
    private ZonedDateTime lastReadingAt;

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
    private UnitOfMeasure unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation", "workTasks" },
        allowSetters = true
    )
    private FunctionalLocation functionalLocation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public UtilityMeter id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMeterCode() {
        return this.meterCode;
    }

    public UtilityMeter meterCode(String meterCode) {
        this.setMeterCode(meterCode);
        return this;
    }

    public void setMeterCode(String meterCode) {
        this.meterCode = meterCode;
    }

    public String getName() {
        return this.name;
    }

    public UtilityMeter name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UtilityType getUtilityType() {
        return this.utilityType;
    }

    public UtilityMeter utilityType(UtilityType utilityType) {
        this.setUtilityType(utilityType);
        return this;
    }

    public void setUtilityType(UtilityType utilityType) {
        this.utilityType = utilityType;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public UtilityMeter serialNumber(String serialNumber) {
        this.setSerialNumber(serialNumber);
        return this;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public MeterReadingMode getReadingMode() {
        return this.readingMode;
    }

    public UtilityMeter readingMode(MeterReadingMode readingMode) {
        this.setReadingMode(readingMode);
        return this;
    }

    public void setReadingMode(MeterReadingMode readingMode) {
        this.readingMode = readingMode;
    }

    public BigDecimal getMultiplier() {
        return this.multiplier;
    }

    public UtilityMeter multiplier(BigDecimal multiplier) {
        this.setMultiplier(multiplier);
        return this;
    }

    public void setMultiplier(BigDecimal multiplier) {
        this.multiplier = multiplier;
    }

    public LocalDate getInstallationDate() {
        return this.installationDate;
    }

    public UtilityMeter installationDate(LocalDate installationDate) {
        this.setInstallationDate(installationDate);
        return this;
    }

    public void setInstallationDate(LocalDate installationDate) {
        this.installationDate = installationDate;
    }

    public Boolean getActive() {
        return this.active;
    }

    public UtilityMeter active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public ZonedDateTime getLastReadingAt() {
        return this.lastReadingAt;
    }

    public UtilityMeter lastReadingAt(ZonedDateTime lastReadingAt) {
        this.setLastReadingAt(lastReadingAt);
        return this;
    }

    public void setLastReadingAt(ZonedDateTime lastReadingAt) {
        this.lastReadingAt = lastReadingAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public UtilityMeter createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public UtilityMeter createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public UtilityMeter lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public UtilityMeter lastModifiedDate(Instant lastModifiedDate) {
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

    public UtilityMeter setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public UnitOfMeasure getUnit() {
        return this.unit;
    }

    public void setUnit(UnitOfMeasure unitOfMeasure) {
        this.unit = unitOfMeasure;
    }

    public UtilityMeter unit(UnitOfMeasure unitOfMeasure) {
        this.setUnit(unitOfMeasure);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public UtilityMeter plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public FunctionalLocation getFunctionalLocation() {
        return this.functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocation functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    public UtilityMeter functionalLocation(FunctionalLocation functionalLocation) {
        this.setFunctionalLocation(functionalLocation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UtilityMeter)) {
            return false;
        }
        return getId() != null && getId().equals(((UtilityMeter) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UtilityMeter{" +
            "id=" + getId() +
            ", meterCode='" + getMeterCode() + "'" +
            ", name='" + getName() + "'" +
            ", utilityType='" + getUtilityType() + "'" +
            ", serialNumber='" + getSerialNumber() + "'" +
            ", readingMode='" + getReadingMode() + "'" +
            ", multiplier=" + getMultiplier() +
            ", installationDate='" + getInstallationDate() + "'" +
            ", active='" + getActive() + "'" +
            ", lastReadingAt='" + getLastReadingAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

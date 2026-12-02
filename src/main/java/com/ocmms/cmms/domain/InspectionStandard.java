package com.ocmms.cmms.domain;

import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A InspectionStandard.
 */
@Entity
@Table(name = "inspection_standard")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InspectionStandard implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "standard_code", nullable = false, unique = true)
    private String standardCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "version", nullable = false)
    private Integer version;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MaintenanceStandardStatus status;

    @Lob
    @Column(name = "description")
    private String description;

    @Column(name = "frequency_value")
    private Integer frequencyValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "frequency_unit")
    private MaintenanceIntervalUnit frequencyUnit;

    @Column(name = "valid_from")
    private LocalDate validFrom;

    @Column(name = "valid_to")
    private LocalDate validTo;

    @Column(name = "approved_at")
    private ZonedDateTime approvedAt;

    @Lob
    @Column(name = "notes")
    private String notes;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public InspectionStandard id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStandardCode() {
        return this.standardCode;
    }

    public InspectionStandard standardCode(String standardCode) {
        this.setStandardCode(standardCode);
        return this;
    }

    public void setStandardCode(String standardCode) {
        this.standardCode = standardCode;
    }

    public String getName() {
        return this.name;
    }

    public InspectionStandard name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getVersion() {
        return this.version;
    }

    public InspectionStandard version(Integer version) {
        this.setVersion(version);
        return this;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public MaintenanceStandardStatus getStatus() {
        return this.status;
    }

    public InspectionStandard status(MaintenanceStandardStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(MaintenanceStandardStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return this.description;
    }

    public InspectionStandard description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getFrequencyValue() {
        return this.frequencyValue;
    }

    public InspectionStandard frequencyValue(Integer frequencyValue) {
        this.setFrequencyValue(frequencyValue);
        return this;
    }

    public void setFrequencyValue(Integer frequencyValue) {
        this.frequencyValue = frequencyValue;
    }

    public MaintenanceIntervalUnit getFrequencyUnit() {
        return this.frequencyUnit;
    }

    public InspectionStandard frequencyUnit(MaintenanceIntervalUnit frequencyUnit) {
        this.setFrequencyUnit(frequencyUnit);
        return this;
    }

    public void setFrequencyUnit(MaintenanceIntervalUnit frequencyUnit) {
        this.frequencyUnit = frequencyUnit;
    }

    public LocalDate getValidFrom() {
        return this.validFrom;
    }

    public InspectionStandard validFrom(LocalDate validFrom) {
        this.setValidFrom(validFrom);
        return this;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return this.validTo;
    }

    public InspectionStandard validTo(LocalDate validTo) {
        this.setValidTo(validTo);
        return this;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public ZonedDateTime getApprovedAt() {
        return this.approvedAt;
    }

    public InspectionStandard approvedAt(ZonedDateTime approvedAt) {
        this.setApprovedAt(approvedAt);
        return this;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getNotes() {
        return this.notes;
    }

    public InspectionStandard notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InspectionStandard)) {
            return false;
        }
        return getId() != null && getId().equals(((InspectionStandard) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InspectionStandard{" +
            "id=" + getId() +
            ", standardCode='" + getStandardCode() + "'" +
            ", name='" + getName() + "'" +
            ", version=" + getVersion() +
            ", status='" + getStatus() + "'" +
            ", description='" + getDescription() + "'" +
            ", frequencyValue=" + getFrequencyValue() +
            ", frequencyUnit='" + getFrequencyUnit() + "'" +
            ", validFrom='" + getValidFrom() + "'" +
            ", validTo='" + getValidTo() + "'" +
            ", approvedAt='" + getApprovedAt() + "'" +
            ", notes='" + getNotes() + "'" +
            "}";
    }
}

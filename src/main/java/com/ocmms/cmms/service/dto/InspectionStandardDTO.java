package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.InspectionStandard} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InspectionStandardDTO implements Serializable {

    private Long id;

    @NotNull
    private String standardCode;

    @NotNull
    private String name;

    @NotNull
    private Integer version;

    @NotNull
    private MaintenanceStandardStatus status;

    @Lob
    private String description;

    private Integer frequencyValue;

    private MaintenanceIntervalUnit frequencyUnit;

    private LocalDate validFrom;

    private LocalDate validTo;

    private ZonedDateTime approvedAt;

    @Lob
    private String notes;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStandardCode() {
        return standardCode;
    }

    public void setStandardCode(String standardCode) {
        this.standardCode = standardCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public MaintenanceStandardStatus getStatus() {
        return status;
    }

    public void setStatus(MaintenanceStandardStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getFrequencyValue() {
        return frequencyValue;
    }

    public void setFrequencyValue(Integer frequencyValue) {
        this.frequencyValue = frequencyValue;
    }

    public MaintenanceIntervalUnit getFrequencyUnit() {
        return frequencyUnit;
    }

    public void setFrequencyUnit(MaintenanceIntervalUnit frequencyUnit) {
        this.frequencyUnit = frequencyUnit;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public ZonedDateTime getApprovedAt() {
        return approvedAt;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InspectionStandardDTO)) {
            return false;
        }

        InspectionStandardDTO inspectionStandardDTO = (InspectionStandardDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, inspectionStandardDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InspectionStandardDTO{" +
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
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

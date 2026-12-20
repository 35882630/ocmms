package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceStrategy;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaintenanceStandard} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceStandardDTO implements Serializable {

    private Long id;

    @NotNull
    private String standardCode;

    @NotNull
    private String name;

    @NotNull
    private Integer version;

    @NotNull
    private MaintenanceStrategy strategy;

    @NotNull
    private MaintenanceStandardStatus status;

    @Lob
    private String description;

    private Integer intervalValue;

    private MaintenanceIntervalUnit intervalUnit;

    @Lob
    private String recommendedAction;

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

    public MaintenanceStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(MaintenanceStrategy strategy) {
        this.strategy = strategy;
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

    public Integer getIntervalValue() {
        return intervalValue;
    }

    public void setIntervalValue(Integer intervalValue) {
        this.intervalValue = intervalValue;
    }

    public MaintenanceIntervalUnit getIntervalUnit() {
        return intervalUnit;
    }

    public void setIntervalUnit(MaintenanceIntervalUnit intervalUnit) {
        this.intervalUnit = intervalUnit;
    }

    public String getRecommendedAction() {
        return recommendedAction;
    }

    public void setRecommendedAction(String recommendedAction) {
        this.recommendedAction = recommendedAction;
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
        if (!(o instanceof MaintenanceStandardDTO)) {
            return false;
        }

        MaintenanceStandardDTO maintenanceStandardDTO = (MaintenanceStandardDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, maintenanceStandardDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceStandardDTO{" +
            "id=" + getId() +
            ", standardCode='" + getStandardCode() + "'" +
            ", name='" + getName() + "'" +
            ", version=" + getVersion() +
            ", strategy='" + getStrategy() + "'" +
            ", status='" + getStatus() + "'" +
            ", description='" + getDescription() + "'" +
            ", intervalValue=" + getIntervalValue() +
            ", intervalUnit='" + getIntervalUnit() + "'" +
            ", recommendedAction='" + getRecommendedAction() + "'" +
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

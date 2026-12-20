package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkAtHeightPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkAtHeightPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private BigDecimal workHeightMeters;

    @NotNull
    private Boolean fallProtectionRequired;

    @NotNull
    private Boolean fallProtectionInspected;

    @NotNull
    private Boolean scaffoldUsed;

    @NotNull
    private Boolean scaffoldInspectionValid;

    @NotNull
    private String rescuePlan;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkPermitDTO workPermit;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getWorkHeightMeters() {
        return workHeightMeters;
    }

    public void setWorkHeightMeters(BigDecimal workHeightMeters) {
        this.workHeightMeters = workHeightMeters;
    }

    public Boolean getFallProtectionRequired() {
        return fallProtectionRequired;
    }

    public void setFallProtectionRequired(Boolean fallProtectionRequired) {
        this.fallProtectionRequired = fallProtectionRequired;
    }

    public Boolean getFallProtectionInspected() {
        return fallProtectionInspected;
    }

    public void setFallProtectionInspected(Boolean fallProtectionInspected) {
        this.fallProtectionInspected = fallProtectionInspected;
    }

    public Boolean getScaffoldUsed() {
        return scaffoldUsed;
    }

    public void setScaffoldUsed(Boolean scaffoldUsed) {
        this.scaffoldUsed = scaffoldUsed;
    }

    public Boolean getScaffoldInspectionValid() {
        return scaffoldInspectionValid;
    }

    public void setScaffoldInspectionValid(Boolean scaffoldInspectionValid) {
        this.scaffoldInspectionValid = scaffoldInspectionValid;
    }

    public String getRescuePlan() {
        return rescuePlan;
    }

    public void setRescuePlan(String rescuePlan) {
        this.rescuePlan = rescuePlan;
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

    public WorkPermitDTO getWorkPermit() {
        return workPermit;
    }

    public void setWorkPermit(WorkPermitDTO workPermit) {
        this.workPermit = workPermit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkAtHeightPermitDTO)) {
            return false;
        }

        WorkAtHeightPermitDTO workAtHeightPermitDTO = (WorkAtHeightPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workAtHeightPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkAtHeightPermitDTO{" +
            "id=" + getId() +
            ", workHeightMeters=" + getWorkHeightMeters() +
            ", fallProtectionRequired='" + getFallProtectionRequired() + "'" +
            ", fallProtectionInspected='" + getFallProtectionInspected() + "'" +
            ", scaffoldUsed='" + getScaffoldUsed() + "'" +
            ", scaffoldInspectionValid='" + getScaffoldInspectionValid() + "'" +
            ", rescuePlan='" + getRescuePlan() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}

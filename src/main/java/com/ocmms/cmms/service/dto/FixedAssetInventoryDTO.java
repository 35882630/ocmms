package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryStatus;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.FixedAssetInventory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAssetInventoryDTO implements Serializable {

    private Long id;

    @NotNull
    private String inventoryCode;

    @NotNull
    private String name;

    @NotNull
    private FixedAssetInventoryType inventoryType;

    @NotNull
    private FixedAssetInventoryStatus status;

    @Lob
    private String scopeDescription;

    @NotNull
    private LocalDate inventoryDate;

    private ZonedDateTime plannedStart;

    private ZonedDateTime plannedFinish;

    private ZonedDateTime startedAt;

    private ZonedDateTime submittedAt;

    private ZonedDateTime approvedAt;

    private ZonedDateTime closedAt;

    @NotNull
    private Boolean includeDisposedAssets;

    @Lob
    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO coordinator;

    private OrganizationMemberDTO approvedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInventoryCode() {
        return inventoryCode;
    }

    public void setInventoryCode(String inventoryCode) {
        this.inventoryCode = inventoryCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FixedAssetInventoryType getInventoryType() {
        return inventoryType;
    }

    public void setInventoryType(FixedAssetInventoryType inventoryType) {
        this.inventoryType = inventoryType;
    }

    public FixedAssetInventoryStatus getStatus() {
        return status;
    }

    public void setStatus(FixedAssetInventoryStatus status) {
        this.status = status;
    }

    public String getScopeDescription() {
        return scopeDescription;
    }

    public void setScopeDescription(String scopeDescription) {
        this.scopeDescription = scopeDescription;
    }

    public LocalDate getInventoryDate() {
        return inventoryDate;
    }

    public void setInventoryDate(LocalDate inventoryDate) {
        this.inventoryDate = inventoryDate;
    }

    public ZonedDateTime getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedFinish() {
        return plannedFinish;
    }

    public void setPlannedFinish(ZonedDateTime plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public ZonedDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(ZonedDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public ZonedDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public ZonedDateTime getApprovedAt() {
        return approvedAt;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public ZonedDateTime getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(ZonedDateTime closedAt) {
        this.closedAt = closedAt;
    }

    public Boolean getIncludeDisposedAssets() {
        return includeDisposedAssets;
    }

    public void setIncludeDisposedAssets(Boolean includeDisposedAssets) {
        this.includeDisposedAssets = includeDisposedAssets;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public OrganizationMemberDTO getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(OrganizationMemberDTO coordinator) {
        this.coordinator = coordinator;
    }

    public OrganizationMemberDTO getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(OrganizationMemberDTO approvedBy) {
        this.approvedBy = approvedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FixedAssetInventoryDTO)) {
            return false;
        }

        FixedAssetInventoryDTO fixedAssetInventoryDTO = (FixedAssetInventoryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, fixedAssetInventoryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAssetInventoryDTO{" +
            "id=" + getId() +
            ", inventoryCode='" + getInventoryCode() + "'" +
            ", name='" + getName() + "'" +
            ", inventoryType='" + getInventoryType() + "'" +
            ", status='" + getStatus() + "'" +
            ", scopeDescription='" + getScopeDescription() + "'" +
            ", inventoryDate='" + getInventoryDate() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedFinish='" + getPlannedFinish() + "'" +
            ", startedAt='" + getStartedAt() + "'" +
            ", submittedAt='" + getSubmittedAt() + "'" +
            ", approvedAt='" + getApprovedAt() + "'" +
            ", closedAt='" + getClosedAt() + "'" +
            ", includeDisposedAssets='" + getIncludeDisposedAssets() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", coordinator=" + getCoordinator() +
            ", approvedBy=" + getApprovedBy() +
            "}";
    }
}

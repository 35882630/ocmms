package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.FixedAsset} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAssetDTO implements Serializable {

    private Long id;

    @NotNull
    private String assetCode;

    private String description;

    private String localDescription;

    private LocalDate acquiredDate;

    private LocalDate capitalizedDate;

    private BigDecimal capitalizedValue;

    private Integer depreciationYear;

    private String projectNumber;

    private String contract;

    private String department;

    private String location;

    private String room;

    private String memo;

    private LocalDate disposedDate;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private AssetStatusDTO assetStatus;

    private AssetTypeDTO assetType;

    private OrganizationDTO organization;

    private OrganizationMemberDTO focalPoint;

    private CurrencyDTO capitalizedCurrency;

    private CostCenterDTO costCenter;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocalDescription() {
        return localDescription;
    }

    public void setLocalDescription(String localDescription) {
        this.localDescription = localDescription;
    }

    public LocalDate getAcquiredDate() {
        return acquiredDate;
    }

    public void setAcquiredDate(LocalDate acquiredDate) {
        this.acquiredDate = acquiredDate;
    }

    public LocalDate getCapitalizedDate() {
        return capitalizedDate;
    }

    public void setCapitalizedDate(LocalDate capitalizedDate) {
        this.capitalizedDate = capitalizedDate;
    }

    public BigDecimal getCapitalizedValue() {
        return capitalizedValue;
    }

    public void setCapitalizedValue(BigDecimal capitalizedValue) {
        this.capitalizedValue = capitalizedValue;
    }

    public Integer getDepreciationYear() {
        return depreciationYear;
    }

    public void setDepreciationYear(Integer depreciationYear) {
        this.depreciationYear = depreciationYear;
    }

    public String getProjectNumber() {
        return projectNumber;
    }

    public void setProjectNumber(String projectNumber) {
        this.projectNumber = projectNumber;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public LocalDate getDisposedDate() {
        return disposedDate;
    }

    public void setDisposedDate(LocalDate disposedDate) {
        this.disposedDate = disposedDate;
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

    public AssetStatusDTO getAssetStatus() {
        return assetStatus;
    }

    public void setAssetStatus(AssetStatusDTO assetStatus) {
        this.assetStatus = assetStatus;
    }

    public AssetTypeDTO getAssetType() {
        return assetType;
    }

    public void setAssetType(AssetTypeDTO assetType) {
        this.assetType = assetType;
    }

    public OrganizationDTO getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationDTO organization) {
        this.organization = organization;
    }

    public OrganizationMemberDTO getFocalPoint() {
        return focalPoint;
    }

    public void setFocalPoint(OrganizationMemberDTO focalPoint) {
        this.focalPoint = focalPoint;
    }

    public CurrencyDTO getCapitalizedCurrency() {
        return capitalizedCurrency;
    }

    public void setCapitalizedCurrency(CurrencyDTO capitalizedCurrency) {
        this.capitalizedCurrency = capitalizedCurrency;
    }

    public CostCenterDTO getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(CostCenterDTO costCenter) {
        this.costCenter = costCenter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FixedAssetDTO)) {
            return false;
        }

        FixedAssetDTO fixedAssetDTO = (FixedAssetDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, fixedAssetDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAssetDTO{" +
            "id=" + getId() +
            ", assetCode='" + getAssetCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", localDescription='" + getLocalDescription() + "'" +
            ", acquiredDate='" + getAcquiredDate() + "'" +
            ", capitalizedDate='" + getCapitalizedDate() + "'" +
            ", capitalizedValue=" + getCapitalizedValue() +
            ", depreciationYear=" + getDepreciationYear() +
            ", projectNumber='" + getProjectNumber() + "'" +
            ", contract='" + getContract() + "'" +
            ", department='" + getDepartment() + "'" +
            ", location='" + getLocation() + "'" +
            ", room='" + getRoom() + "'" +
            ", memo='" + getMemo() + "'" +
            ", disposedDate='" + getDisposedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", assetStatus=" + getAssetStatus() +
            ", assetType=" + getAssetType() +
            ", organization=" + getOrganization() +
            ", focalPoint=" + getFocalPoint() +
            ", capitalizedCurrency=" + getCapitalizedCurrency() +
            ", costCenter=" + getCostCenter() +
            "}";
    }
}

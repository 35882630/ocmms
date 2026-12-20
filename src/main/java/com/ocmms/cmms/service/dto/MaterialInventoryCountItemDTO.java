package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryMethod;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryResult;
import com.ocmms.cmms.domain.enumeration.FixedAssetObservedCondition;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaterialInventoryCountItem} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryCountItemDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer lineNumber;

    @NotNull
    private FixedAssetInventoryResult resultStatus;

    @NotNull
    private FixedAssetInventoryMethod inventoryMethod;

    private String expectedDepartment;

    private String actualDepartment;

    private String expectedLocation;

    private String actualLocation;

    private String expectedRoom;

    private String actualRoom;

    private String expectedCustodian;

    private String actualCustodian;

    private String expectedMaterialStatus;

    private String observedMaterialCode;

    private String observedDescription;

    private String observedSerialNumber;

    private FixedAssetObservedCondition observedCondition;

    private Boolean locationMatches;

    private Boolean custodianMatches;

    private Boolean conditionMatches;

    private Boolean tagVerified;

    private ZonedDateTime countedAt;

    private String notes;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private MaterialInventoryCountDTO materialInventoryCount;

    private MaterialInventoryDTO materialInventory;

    private OrganizationMemberDTO countedBy;

    private OrganizationMemberDTO confirmedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public FixedAssetInventoryResult getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(FixedAssetInventoryResult resultStatus) {
        this.resultStatus = resultStatus;
    }

    public FixedAssetInventoryMethod getInventoryMethod() {
        return inventoryMethod;
    }

    public void setInventoryMethod(FixedAssetInventoryMethod inventoryMethod) {
        this.inventoryMethod = inventoryMethod;
    }

    public String getExpectedDepartment() {
        return expectedDepartment;
    }

    public void setExpectedDepartment(String expectedDepartment) {
        this.expectedDepartment = expectedDepartment;
    }

    public String getActualDepartment() {
        return actualDepartment;
    }

    public void setActualDepartment(String actualDepartment) {
        this.actualDepartment = actualDepartment;
    }

    public String getExpectedLocation() {
        return expectedLocation;
    }

    public void setExpectedLocation(String expectedLocation) {
        this.expectedLocation = expectedLocation;
    }

    public String getActualLocation() {
        return actualLocation;
    }

    public void setActualLocation(String actualLocation) {
        this.actualLocation = actualLocation;
    }

    public String getExpectedRoom() {
        return expectedRoom;
    }

    public void setExpectedRoom(String expectedRoom) {
        this.expectedRoom = expectedRoom;
    }

    public String getActualRoom() {
        return actualRoom;
    }

    public void setActualRoom(String actualRoom) {
        this.actualRoom = actualRoom;
    }

    public String getExpectedCustodian() {
        return expectedCustodian;
    }

    public void setExpectedCustodian(String expectedCustodian) {
        this.expectedCustodian = expectedCustodian;
    }

    public String getActualCustodian() {
        return actualCustodian;
    }

    public void setActualCustodian(String actualCustodian) {
        this.actualCustodian = actualCustodian;
    }

    public String getExpectedMaterialStatus() {
        return expectedMaterialStatus;
    }

    public void setExpectedMaterialStatus(String expectedMaterialStatus) {
        this.expectedMaterialStatus = expectedMaterialStatus;
    }

    public String getObservedMaterialCode() {
        return observedMaterialCode;
    }

    public void setObservedMaterialCode(String observedMaterialCode) {
        this.observedMaterialCode = observedMaterialCode;
    }

    public String getObservedDescription() {
        return observedDescription;
    }

    public void setObservedDescription(String observedDescription) {
        this.observedDescription = observedDescription;
    }

    public String getObservedSerialNumber() {
        return observedSerialNumber;
    }

    public void setObservedSerialNumber(String observedSerialNumber) {
        this.observedSerialNumber = observedSerialNumber;
    }

    public FixedAssetObservedCondition getObservedCondition() {
        return observedCondition;
    }

    public void setObservedCondition(FixedAssetObservedCondition observedCondition) {
        this.observedCondition = observedCondition;
    }

    public Boolean getLocationMatches() {
        return locationMatches;
    }

    public void setLocationMatches(Boolean locationMatches) {
        this.locationMatches = locationMatches;
    }

    public Boolean getCustodianMatches() {
        return custodianMatches;
    }

    public void setCustodianMatches(Boolean custodianMatches) {
        this.custodianMatches = custodianMatches;
    }

    public Boolean getConditionMatches() {
        return conditionMatches;
    }

    public void setConditionMatches(Boolean conditionMatches) {
        this.conditionMatches = conditionMatches;
    }

    public Boolean getTagVerified() {
        return tagVerified;
    }

    public void setTagVerified(Boolean tagVerified) {
        this.tagVerified = tagVerified;
    }

    public ZonedDateTime getCountedAt() {
        return countedAt;
    }

    public void setCountedAt(ZonedDateTime countedAt) {
        this.countedAt = countedAt;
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

    public MaterialInventoryCountDTO getMaterialInventoryCount() {
        return materialInventoryCount;
    }

    public void setMaterialInventoryCount(MaterialInventoryCountDTO materialInventoryCount) {
        this.materialInventoryCount = materialInventoryCount;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    public OrganizationMemberDTO getCountedBy() {
        return countedBy;
    }

    public void setCountedBy(OrganizationMemberDTO countedBy) {
        this.countedBy = countedBy;
    }

    public OrganizationMemberDTO getConfirmedBy() {
        return confirmedBy;
    }

    public void setConfirmedBy(OrganizationMemberDTO confirmedBy) {
        this.confirmedBy = confirmedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialInventoryCountItemDTO)) {
            return false;
        }

        MaterialInventoryCountItemDTO materialInventoryCountItemDTO = (MaterialInventoryCountItemDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, materialInventoryCountItemDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryCountItemDTO{" +
            "id=" + getId() +
            ", lineNumber=" + getLineNumber() +
            ", resultStatus='" + getResultStatus() + "'" +
            ", inventoryMethod='" + getInventoryMethod() + "'" +
            ", expectedDepartment='" + getExpectedDepartment() + "'" +
            ", actualDepartment='" + getActualDepartment() + "'" +
            ", expectedLocation='" + getExpectedLocation() + "'" +
            ", actualLocation='" + getActualLocation() + "'" +
            ", expectedRoom='" + getExpectedRoom() + "'" +
            ", actualRoom='" + getActualRoom() + "'" +
            ", expectedCustodian='" + getExpectedCustodian() + "'" +
            ", actualCustodian='" + getActualCustodian() + "'" +
            ", expectedMaterialStatus='" + getExpectedMaterialStatus() + "'" +
            ", observedMaterialCode='" + getObservedMaterialCode() + "'" +
            ", observedDescription='" + getObservedDescription() + "'" +
            ", observedSerialNumber='" + getObservedSerialNumber() + "'" +
            ", observedCondition='" + getObservedCondition() + "'" +
            ", locationMatches='" + getLocationMatches() + "'" +
            ", custodianMatches='" + getCustodianMatches() + "'" +
            ", conditionMatches='" + getConditionMatches() + "'" +
            ", tagVerified='" + getTagVerified() + "'" +
            ", countedAt='" + getCountedAt() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", materialInventoryCount=" + getMaterialInventoryCount() +
            ", materialInventory=" + getMaterialInventory() +
            ", countedBy=" + getCountedBy() +
            ", confirmedBy=" + getConfirmedBy() +
            "}";
    }
}

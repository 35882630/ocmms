package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryMethod;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryResult;
import com.ocmms.cmms.domain.enumeration.FixedAssetObservedCondition;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A FixedAssetInventoryItem.
 */
@Entity
@Table(name = "fixed_asset_inventory_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAssetInventoryItem extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "line_number", nullable = false)
    private Integer lineNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "result_status", nullable = false)
    private FixedAssetInventoryResult resultStatus;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "inventory_method", nullable = false)
    private FixedAssetInventoryMethod inventoryMethod;

    @Column(name = "expected_department")
    private String expectedDepartment;

    @Column(name = "actual_department")
    private String actualDepartment;

    @Column(name = "expected_location")
    private String expectedLocation;

    @Column(name = "actual_location")
    private String actualLocation;

    @Column(name = "expected_room")
    private String expectedRoom;

    @Column(name = "actual_room")
    private String actualRoom;

    @Column(name = "expected_custodian")
    private String expectedCustodian;

    @Column(name = "actual_custodian")
    private String actualCustodian;

    @Column(name = "expected_asset_status")
    private String expectedAssetStatus;

    @Column(name = "observed_asset_code")
    private String observedAssetCode;

    @Column(name = "observed_description")
    private String observedDescription;

    @Column(name = "observed_serial_number")
    private String observedSerialNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "observed_condition")
    private FixedAssetObservedCondition observedCondition;

    @Column(name = "location_matches")
    private Boolean locationMatches;

    @Column(name = "custodian_matches")
    private Boolean custodianMatches;

    @Column(name = "condition_matches")
    private Boolean conditionMatches;

    @Column(name = "tag_verified")
    private Boolean tagVerified;

    @Column(name = "counted_at")
    private ZonedDateTime countedAt;

    @Lob
    @Column(name = "notes")
    private String notes;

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
    @JsonIgnoreProperties(value = { "coordinator", "approvedBy" }, allowSetters = true)
    private FixedAssetInventory inventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "assetStatus", "assetType", "organization", "focalPoint", "capitalizedCurrency", "costCenter" },
        allowSetters = true
    )
    private FixedAsset fixedAsset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember countedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "equipment", "materialInventory", "fixedAsset", "lastKnownFunctionalLocation", "lastKnownWarehouse" },
        allowSetters = true
    )
    private RfidTag rfidTag;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FixedAssetInventoryItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getLineNumber() {
        return this.lineNumber;
    }

    public FixedAssetInventoryItem lineNumber(Integer lineNumber) {
        this.setLineNumber(lineNumber);
        return this;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public FixedAssetInventoryResult getResultStatus() {
        return this.resultStatus;
    }

    public FixedAssetInventoryItem resultStatus(FixedAssetInventoryResult resultStatus) {
        this.setResultStatus(resultStatus);
        return this;
    }

    public void setResultStatus(FixedAssetInventoryResult resultStatus) {
        this.resultStatus = resultStatus;
    }

    public FixedAssetInventoryMethod getInventoryMethod() {
        return this.inventoryMethod;
    }

    public FixedAssetInventoryItem inventoryMethod(FixedAssetInventoryMethod inventoryMethod) {
        this.setInventoryMethod(inventoryMethod);
        return this;
    }

    public void setInventoryMethod(FixedAssetInventoryMethod inventoryMethod) {
        this.inventoryMethod = inventoryMethod;
    }

    public String getExpectedDepartment() {
        return this.expectedDepartment;
    }

    public FixedAssetInventoryItem expectedDepartment(String expectedDepartment) {
        this.setExpectedDepartment(expectedDepartment);
        return this;
    }

    public void setExpectedDepartment(String expectedDepartment) {
        this.expectedDepartment = expectedDepartment;
    }

    public String getActualDepartment() {
        return this.actualDepartment;
    }

    public FixedAssetInventoryItem actualDepartment(String actualDepartment) {
        this.setActualDepartment(actualDepartment);
        return this;
    }

    public void setActualDepartment(String actualDepartment) {
        this.actualDepartment = actualDepartment;
    }

    public String getExpectedLocation() {
        return this.expectedLocation;
    }

    public FixedAssetInventoryItem expectedLocation(String expectedLocation) {
        this.setExpectedLocation(expectedLocation);
        return this;
    }

    public void setExpectedLocation(String expectedLocation) {
        this.expectedLocation = expectedLocation;
    }

    public String getActualLocation() {
        return this.actualLocation;
    }

    public FixedAssetInventoryItem actualLocation(String actualLocation) {
        this.setActualLocation(actualLocation);
        return this;
    }

    public void setActualLocation(String actualLocation) {
        this.actualLocation = actualLocation;
    }

    public String getExpectedRoom() {
        return this.expectedRoom;
    }

    public FixedAssetInventoryItem expectedRoom(String expectedRoom) {
        this.setExpectedRoom(expectedRoom);
        return this;
    }

    public void setExpectedRoom(String expectedRoom) {
        this.expectedRoom = expectedRoom;
    }

    public String getActualRoom() {
        return this.actualRoom;
    }

    public FixedAssetInventoryItem actualRoom(String actualRoom) {
        this.setActualRoom(actualRoom);
        return this;
    }

    public void setActualRoom(String actualRoom) {
        this.actualRoom = actualRoom;
    }

    public String getExpectedCustodian() {
        return this.expectedCustodian;
    }

    public FixedAssetInventoryItem expectedCustodian(String expectedCustodian) {
        this.setExpectedCustodian(expectedCustodian);
        return this;
    }

    public void setExpectedCustodian(String expectedCustodian) {
        this.expectedCustodian = expectedCustodian;
    }

    public String getActualCustodian() {
        return this.actualCustodian;
    }

    public FixedAssetInventoryItem actualCustodian(String actualCustodian) {
        this.setActualCustodian(actualCustodian);
        return this;
    }

    public void setActualCustodian(String actualCustodian) {
        this.actualCustodian = actualCustodian;
    }

    public String getExpectedAssetStatus() {
        return this.expectedAssetStatus;
    }

    public FixedAssetInventoryItem expectedAssetStatus(String expectedAssetStatus) {
        this.setExpectedAssetStatus(expectedAssetStatus);
        return this;
    }

    public void setExpectedAssetStatus(String expectedAssetStatus) {
        this.expectedAssetStatus = expectedAssetStatus;
    }

    public String getObservedAssetCode() {
        return this.observedAssetCode;
    }

    public FixedAssetInventoryItem observedAssetCode(String observedAssetCode) {
        this.setObservedAssetCode(observedAssetCode);
        return this;
    }

    public void setObservedAssetCode(String observedAssetCode) {
        this.observedAssetCode = observedAssetCode;
    }

    public String getObservedDescription() {
        return this.observedDescription;
    }

    public FixedAssetInventoryItem observedDescription(String observedDescription) {
        this.setObservedDescription(observedDescription);
        return this;
    }

    public void setObservedDescription(String observedDescription) {
        this.observedDescription = observedDescription;
    }

    public String getObservedSerialNumber() {
        return this.observedSerialNumber;
    }

    public FixedAssetInventoryItem observedSerialNumber(String observedSerialNumber) {
        this.setObservedSerialNumber(observedSerialNumber);
        return this;
    }

    public void setObservedSerialNumber(String observedSerialNumber) {
        this.observedSerialNumber = observedSerialNumber;
    }

    public FixedAssetObservedCondition getObservedCondition() {
        return this.observedCondition;
    }

    public FixedAssetInventoryItem observedCondition(FixedAssetObservedCondition observedCondition) {
        this.setObservedCondition(observedCondition);
        return this;
    }

    public void setObservedCondition(FixedAssetObservedCondition observedCondition) {
        this.observedCondition = observedCondition;
    }

    public Boolean getLocationMatches() {
        return this.locationMatches;
    }

    public FixedAssetInventoryItem locationMatches(Boolean locationMatches) {
        this.setLocationMatches(locationMatches);
        return this;
    }

    public void setLocationMatches(Boolean locationMatches) {
        this.locationMatches = locationMatches;
    }

    public Boolean getCustodianMatches() {
        return this.custodianMatches;
    }

    public FixedAssetInventoryItem custodianMatches(Boolean custodianMatches) {
        this.setCustodianMatches(custodianMatches);
        return this;
    }

    public void setCustodianMatches(Boolean custodianMatches) {
        this.custodianMatches = custodianMatches;
    }

    public Boolean getConditionMatches() {
        return this.conditionMatches;
    }

    public FixedAssetInventoryItem conditionMatches(Boolean conditionMatches) {
        this.setConditionMatches(conditionMatches);
        return this;
    }

    public void setConditionMatches(Boolean conditionMatches) {
        this.conditionMatches = conditionMatches;
    }

    public Boolean getTagVerified() {
        return this.tagVerified;
    }

    public FixedAssetInventoryItem tagVerified(Boolean tagVerified) {
        this.setTagVerified(tagVerified);
        return this;
    }

    public void setTagVerified(Boolean tagVerified) {
        this.tagVerified = tagVerified;
    }

    public ZonedDateTime getCountedAt() {
        return this.countedAt;
    }

    public FixedAssetInventoryItem countedAt(ZonedDateTime countedAt) {
        this.setCountedAt(countedAt);
        return this;
    }

    public void setCountedAt(ZonedDateTime countedAt) {
        this.countedAt = countedAt;
    }

    public String getNotes() {
        return this.notes;
    }

    public FixedAssetInventoryItem notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public FixedAssetInventoryItem createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public FixedAssetInventoryItem createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public FixedAssetInventoryItem lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public FixedAssetInventoryItem lastModifiedDate(Instant lastModifiedDate) {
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

    public FixedAssetInventoryItem setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public FixedAssetInventory getInventory() {
        return this.inventory;
    }

    public void setInventory(FixedAssetInventory fixedAssetInventory) {
        this.inventory = fixedAssetInventory;
    }

    public FixedAssetInventoryItem inventory(FixedAssetInventory fixedAssetInventory) {
        this.setInventory(fixedAssetInventory);
        return this;
    }

    public FixedAsset getFixedAsset() {
        return this.fixedAsset;
    }

    public void setFixedAsset(FixedAsset fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    public FixedAssetInventoryItem fixedAsset(FixedAsset fixedAsset) {
        this.setFixedAsset(fixedAsset);
        return this;
    }

    public OrganizationMember getCountedBy() {
        return this.countedBy;
    }

    public void setCountedBy(OrganizationMember organizationMember) {
        this.countedBy = organizationMember;
    }

    public FixedAssetInventoryItem countedBy(OrganizationMember organizationMember) {
        this.setCountedBy(organizationMember);
        return this;
    }

    public RfidTag getRfidTag() {
        return this.rfidTag;
    }

    public void setRfidTag(RfidTag rfidTag) {
        this.rfidTag = rfidTag;
    }

    public FixedAssetInventoryItem rfidTag(RfidTag rfidTag) {
        this.setRfidTag(rfidTag);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FixedAssetInventoryItem)) {
            return false;
        }
        return getId() != null && getId().equals(((FixedAssetInventoryItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAssetInventoryItem{" +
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
            ", expectedAssetStatus='" + getExpectedAssetStatus() + "'" +
            ", observedAssetCode='" + getObservedAssetCode() + "'" +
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
            "}";
    }
}

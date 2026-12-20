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
 * A MaterialInventoryCountItem.
 */
@Entity
@Table(name = "material_inventory_count_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryCountItem extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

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

    @Column(name = "expected_material_status")
    private String expectedMaterialStatus;

    @Column(name = "observed_material_code")
    private String observedMaterialCode;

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

    @Column(name = "notes")
    private String notes;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "coordinator", "approvedBy" }, allowSetters = true)
    private MaterialInventoryCount materialInventoryCount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "owner",
            "abcIndicator",
            "unitOfMeasure",
            "materialType",
            "materialDiscipline",
            "materialCategory",
            "instockType",
            "unspscCode",
            "materialInstocks",
        },
        allowSetters = true
    )
    private MaterialInventory materialInventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember countedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember confirmedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaterialInventoryCountItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getLineNumber() {
        return this.lineNumber;
    }

    public MaterialInventoryCountItem lineNumber(Integer lineNumber) {
        this.setLineNumber(lineNumber);
        return this;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public FixedAssetInventoryResult getResultStatus() {
        return this.resultStatus;
    }

    public MaterialInventoryCountItem resultStatus(FixedAssetInventoryResult resultStatus) {
        this.setResultStatus(resultStatus);
        return this;
    }

    public void setResultStatus(FixedAssetInventoryResult resultStatus) {
        this.resultStatus = resultStatus;
    }

    public FixedAssetInventoryMethod getInventoryMethod() {
        return this.inventoryMethod;
    }

    public MaterialInventoryCountItem inventoryMethod(FixedAssetInventoryMethod inventoryMethod) {
        this.setInventoryMethod(inventoryMethod);
        return this;
    }

    public void setInventoryMethod(FixedAssetInventoryMethod inventoryMethod) {
        this.inventoryMethod = inventoryMethod;
    }

    public String getExpectedDepartment() {
        return this.expectedDepartment;
    }

    public MaterialInventoryCountItem expectedDepartment(String expectedDepartment) {
        this.setExpectedDepartment(expectedDepartment);
        return this;
    }

    public void setExpectedDepartment(String expectedDepartment) {
        this.expectedDepartment = expectedDepartment;
    }

    public String getActualDepartment() {
        return this.actualDepartment;
    }

    public MaterialInventoryCountItem actualDepartment(String actualDepartment) {
        this.setActualDepartment(actualDepartment);
        return this;
    }

    public void setActualDepartment(String actualDepartment) {
        this.actualDepartment = actualDepartment;
    }

    public String getExpectedLocation() {
        return this.expectedLocation;
    }

    public MaterialInventoryCountItem expectedLocation(String expectedLocation) {
        this.setExpectedLocation(expectedLocation);
        return this;
    }

    public void setExpectedLocation(String expectedLocation) {
        this.expectedLocation = expectedLocation;
    }

    public String getActualLocation() {
        return this.actualLocation;
    }

    public MaterialInventoryCountItem actualLocation(String actualLocation) {
        this.setActualLocation(actualLocation);
        return this;
    }

    public void setActualLocation(String actualLocation) {
        this.actualLocation = actualLocation;
    }

    public String getExpectedRoom() {
        return this.expectedRoom;
    }

    public MaterialInventoryCountItem expectedRoom(String expectedRoom) {
        this.setExpectedRoom(expectedRoom);
        return this;
    }

    public void setExpectedRoom(String expectedRoom) {
        this.expectedRoom = expectedRoom;
    }

    public String getActualRoom() {
        return this.actualRoom;
    }

    public MaterialInventoryCountItem actualRoom(String actualRoom) {
        this.setActualRoom(actualRoom);
        return this;
    }

    public void setActualRoom(String actualRoom) {
        this.actualRoom = actualRoom;
    }

    public String getExpectedCustodian() {
        return this.expectedCustodian;
    }

    public MaterialInventoryCountItem expectedCustodian(String expectedCustodian) {
        this.setExpectedCustodian(expectedCustodian);
        return this;
    }

    public void setExpectedCustodian(String expectedCustodian) {
        this.expectedCustodian = expectedCustodian;
    }

    public String getActualCustodian() {
        return this.actualCustodian;
    }

    public MaterialInventoryCountItem actualCustodian(String actualCustodian) {
        this.setActualCustodian(actualCustodian);
        return this;
    }

    public void setActualCustodian(String actualCustodian) {
        this.actualCustodian = actualCustodian;
    }

    public String getExpectedMaterialStatus() {
        return this.expectedMaterialStatus;
    }

    public MaterialInventoryCountItem expectedMaterialStatus(String expectedMaterialStatus) {
        this.setExpectedMaterialStatus(expectedMaterialStatus);
        return this;
    }

    public void setExpectedMaterialStatus(String expectedMaterialStatus) {
        this.expectedMaterialStatus = expectedMaterialStatus;
    }

    public String getObservedMaterialCode() {
        return this.observedMaterialCode;
    }

    public MaterialInventoryCountItem observedMaterialCode(String observedMaterialCode) {
        this.setObservedMaterialCode(observedMaterialCode);
        return this;
    }

    public void setObservedMaterialCode(String observedMaterialCode) {
        this.observedMaterialCode = observedMaterialCode;
    }

    public String getObservedDescription() {
        return this.observedDescription;
    }

    public MaterialInventoryCountItem observedDescription(String observedDescription) {
        this.setObservedDescription(observedDescription);
        return this;
    }

    public void setObservedDescription(String observedDescription) {
        this.observedDescription = observedDescription;
    }

    public String getObservedSerialNumber() {
        return this.observedSerialNumber;
    }

    public MaterialInventoryCountItem observedSerialNumber(String observedSerialNumber) {
        this.setObservedSerialNumber(observedSerialNumber);
        return this;
    }

    public void setObservedSerialNumber(String observedSerialNumber) {
        this.observedSerialNumber = observedSerialNumber;
    }

    public FixedAssetObservedCondition getObservedCondition() {
        return this.observedCondition;
    }

    public MaterialInventoryCountItem observedCondition(FixedAssetObservedCondition observedCondition) {
        this.setObservedCondition(observedCondition);
        return this;
    }

    public void setObservedCondition(FixedAssetObservedCondition observedCondition) {
        this.observedCondition = observedCondition;
    }

    public Boolean getLocationMatches() {
        return this.locationMatches;
    }

    public MaterialInventoryCountItem locationMatches(Boolean locationMatches) {
        this.setLocationMatches(locationMatches);
        return this;
    }

    public void setLocationMatches(Boolean locationMatches) {
        this.locationMatches = locationMatches;
    }

    public Boolean getCustodianMatches() {
        return this.custodianMatches;
    }

    public MaterialInventoryCountItem custodianMatches(Boolean custodianMatches) {
        this.setCustodianMatches(custodianMatches);
        return this;
    }

    public void setCustodianMatches(Boolean custodianMatches) {
        this.custodianMatches = custodianMatches;
    }

    public Boolean getConditionMatches() {
        return this.conditionMatches;
    }

    public MaterialInventoryCountItem conditionMatches(Boolean conditionMatches) {
        this.setConditionMatches(conditionMatches);
        return this;
    }

    public void setConditionMatches(Boolean conditionMatches) {
        this.conditionMatches = conditionMatches;
    }

    public Boolean getTagVerified() {
        return this.tagVerified;
    }

    public MaterialInventoryCountItem tagVerified(Boolean tagVerified) {
        this.setTagVerified(tagVerified);
        return this;
    }

    public void setTagVerified(Boolean tagVerified) {
        this.tagVerified = tagVerified;
    }

    public ZonedDateTime getCountedAt() {
        return this.countedAt;
    }

    public MaterialInventoryCountItem countedAt(ZonedDateTime countedAt) {
        this.setCountedAt(countedAt);
        return this;
    }

    public void setCountedAt(ZonedDateTime countedAt) {
        this.countedAt = countedAt;
    }

    public String getNotes() {
        return this.notes;
    }

    public MaterialInventoryCountItem notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Inherited createdBy methods
    public MaterialInventoryCountItem createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public MaterialInventoryCountItem createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public MaterialInventoryCountItem lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public MaterialInventoryCountItem lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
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

    public MaterialInventoryCountItem setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MaterialInventoryCount getMaterialInventoryCount() {
        return this.materialInventoryCount;
    }

    public void setMaterialInventoryCount(MaterialInventoryCount materialInventoryCount) {
        this.materialInventoryCount = materialInventoryCount;
    }

    public MaterialInventoryCountItem materialInventoryCount(MaterialInventoryCount materialInventoryCount) {
        this.setMaterialInventoryCount(materialInventoryCount);
        return this;
    }

    public MaterialInventory getMaterialInventory() {
        return this.materialInventory;
    }

    public void setMaterialInventory(MaterialInventory materialInventory) {
        this.materialInventory = materialInventory;
    }

    public MaterialInventoryCountItem materialInventory(MaterialInventory materialInventory) {
        this.setMaterialInventory(materialInventory);
        return this;
    }

    public OrganizationMember getCountedBy() {
        return this.countedBy;
    }

    public void setCountedBy(OrganizationMember organizationMember) {
        this.countedBy = organizationMember;
    }

    public MaterialInventoryCountItem countedBy(OrganizationMember organizationMember) {
        this.setCountedBy(organizationMember);
        return this;
    }

    public OrganizationMember getConfirmedBy() {
        return this.confirmedBy;
    }

    public void setConfirmedBy(OrganizationMember organizationMember) {
        this.confirmedBy = organizationMember;
    }

    public MaterialInventoryCountItem confirmedBy(OrganizationMember organizationMember) {
        this.setConfirmedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialInventoryCountItem)) {
            return false;
        }
        return getId() != null && getId().equals(((MaterialInventoryCountItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryCountItem{" +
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
            "}";
    }
}

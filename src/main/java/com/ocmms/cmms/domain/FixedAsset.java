package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A FixedAsset.
 */
@Entity
@Table(name = "fixed_asset")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAsset extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "asset_code", nullable = false, unique = true)
    private String assetCode;

    @Column(name = "description")
    private String description;

    @Column(name = "local_description")
    private String localDescription;

    @Column(name = "acquired_date")
    private LocalDate acquiredDate;

    @Column(name = "capitalized_date")
    private LocalDate capitalizedDate;

    @Column(name = "capitalized_value", precision = 21, scale = 2)
    private BigDecimal capitalizedValue;

    @Column(name = "depreciation_year")
    private Integer depreciationYear;

    @Column(name = "project_number")
    private String projectNumber;

    @Column(name = "contract")
    private String contract;

    @Column(name = "department")
    private String department;

    @Column(name = "location")
    private String location;

    @Column(name = "room")
    private String room;

    @Column(name = "memo")
    private String memo;

    @Column(name = "disposed_date")
    private LocalDate disposedDate;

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

    @ManyToOne(fetch = FetchType.LAZY)
    private AssetStatus assetStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    private AssetType assetType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentOrganization", "childOrganizationses" }, allowSetters = true)
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember focalPoint;

    @ManyToOne(fetch = FetchType.LAZY)
    private Currency capitalizedCurrency;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private CostCenter costCenter;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FixedAsset id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAssetCode() {
        return this.assetCode;
    }

    public FixedAsset assetCode(String assetCode) {
        this.setAssetCode(assetCode);
        return this;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getDescription() {
        return this.description;
    }

    public FixedAsset description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocalDescription() {
        return this.localDescription;
    }

    public FixedAsset localDescription(String localDescription) {
        this.setLocalDescription(localDescription);
        return this;
    }

    public void setLocalDescription(String localDescription) {
        this.localDescription = localDescription;
    }

    public LocalDate getAcquiredDate() {
        return this.acquiredDate;
    }

    public FixedAsset acquiredDate(LocalDate acquiredDate) {
        this.setAcquiredDate(acquiredDate);
        return this;
    }

    public void setAcquiredDate(LocalDate acquiredDate) {
        this.acquiredDate = acquiredDate;
    }

    public LocalDate getCapitalizedDate() {
        return this.capitalizedDate;
    }

    public FixedAsset capitalizedDate(LocalDate capitalizedDate) {
        this.setCapitalizedDate(capitalizedDate);
        return this;
    }

    public void setCapitalizedDate(LocalDate capitalizedDate) {
        this.capitalizedDate = capitalizedDate;
    }

    public BigDecimal getCapitalizedValue() {
        return this.capitalizedValue;
    }

    public FixedAsset capitalizedValue(BigDecimal capitalizedValue) {
        this.setCapitalizedValue(capitalizedValue);
        return this;
    }

    public void setCapitalizedValue(BigDecimal capitalizedValue) {
        this.capitalizedValue = capitalizedValue;
    }

    public Integer getDepreciationYear() {
        return this.depreciationYear;
    }

    public FixedAsset depreciationYear(Integer depreciationYear) {
        this.setDepreciationYear(depreciationYear);
        return this;
    }

    public void setDepreciationYear(Integer depreciationYear) {
        this.depreciationYear = depreciationYear;
    }

    public String getProjectNumber() {
        return this.projectNumber;
    }

    public FixedAsset projectNumber(String projectNumber) {
        this.setProjectNumber(projectNumber);
        return this;
    }

    public void setProjectNumber(String projectNumber) {
        this.projectNumber = projectNumber;
    }

    public String getContract() {
        return this.contract;
    }

    public FixedAsset contract(String contract) {
        this.setContract(contract);
        return this;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getDepartment() {
        return this.department;
    }

    public FixedAsset department(String department) {
        this.setDepartment(department);
        return this;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLocation() {
        return this.location;
    }

    public FixedAsset location(String location) {
        this.setLocation(location);
        return this;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRoom() {
        return this.room;
    }

    public FixedAsset room(String room) {
        this.setRoom(room);
        return this;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getMemo() {
        return this.memo;
    }

    public FixedAsset memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public LocalDate getDisposedDate() {
        return this.disposedDate;
    }

    public FixedAsset disposedDate(LocalDate disposedDate) {
        this.setDisposedDate(disposedDate);
        return this;
    }

    public void setDisposedDate(LocalDate disposedDate) {
        this.disposedDate = disposedDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public FixedAsset createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public FixedAsset createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public FixedAsset lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public FixedAsset lastModifiedDate(Instant lastModifiedDate) {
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

    public FixedAsset setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public AssetStatus getAssetStatus() {
        return this.assetStatus;
    }

    public void setAssetStatus(AssetStatus assetStatus) {
        this.assetStatus = assetStatus;
    }

    public FixedAsset assetStatus(AssetStatus assetStatus) {
        this.setAssetStatus(assetStatus);
        return this;
    }

    public AssetType getAssetType() {
        return this.assetType;
    }

    public void setAssetType(AssetType assetType) {
        this.assetType = assetType;
    }

    public FixedAsset assetType(AssetType assetType) {
        this.setAssetType(assetType);
        return this;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public FixedAsset organization(Organization organization) {
        this.setOrganization(organization);
        return this;
    }

    public OrganizationMember getFocalPoint() {
        return this.focalPoint;
    }

    public void setFocalPoint(OrganizationMember organizationMember) {
        this.focalPoint = organizationMember;
    }

    public FixedAsset focalPoint(OrganizationMember organizationMember) {
        this.setFocalPoint(organizationMember);
        return this;
    }

    public Currency getCapitalizedCurrency() {
        return this.capitalizedCurrency;
    }

    public void setCapitalizedCurrency(Currency currency) {
        this.capitalizedCurrency = currency;
    }

    public FixedAsset capitalizedCurrency(Currency currency) {
        this.setCapitalizedCurrency(currency);
        return this;
    }

    public CostCenter getCostCenter() {
        return this.costCenter;
    }

    public void setCostCenter(CostCenter costCenter) {
        this.costCenter = costCenter;
    }

    public FixedAsset costCenter(CostCenter costCenter) {
        this.setCostCenter(costCenter);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FixedAsset)) {
            return false;
        }
        return getId() != null && getId().equals(((FixedAsset) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAsset{" +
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
            "}";
    }
}

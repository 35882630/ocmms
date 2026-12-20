package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryStatus;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A FixedAssetInventory.
 */
@Entity
@Table(name = "fixed_asset_inventory")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAssetInventory extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "inventory_code", nullable = false, unique = true)
    private String inventoryCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "inventory_type", nullable = false)
    private FixedAssetInventoryType inventoryType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private FixedAssetInventoryStatus status;

    @Lob
    @Column(name = "scope_description")
    private String scopeDescription;

    @NotNull
    @Column(name = "inventory_date", nullable = false)
    private LocalDate inventoryDate;

    @Column(name = "planned_start")
    private ZonedDateTime plannedStart;

    @Column(name = "planned_finish")
    private ZonedDateTime plannedFinish;

    @Column(name = "started_at")
    private ZonedDateTime startedAt;

    @Column(name = "submitted_at")
    private ZonedDateTime submittedAt;

    @Column(name = "approved_at")
    private ZonedDateTime approvedAt;

    @Column(name = "closed_at")
    private ZonedDateTime closedAt;

    @NotNull
    @Column(name = "include_disposed_assets", nullable = false)
    private Boolean includeDisposedAssets;

    @Lob
    @Column(name = "memo")
    private String memo;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember coordinator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approvedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FixedAssetInventory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInventoryCode() {
        return this.inventoryCode;
    }

    public FixedAssetInventory inventoryCode(String inventoryCode) {
        this.setInventoryCode(inventoryCode);
        return this;
    }

    public void setInventoryCode(String inventoryCode) {
        this.inventoryCode = inventoryCode;
    }

    public String getName() {
        return this.name;
    }

    public FixedAssetInventory name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FixedAssetInventoryType getInventoryType() {
        return this.inventoryType;
    }

    public FixedAssetInventory inventoryType(FixedAssetInventoryType inventoryType) {
        this.setInventoryType(inventoryType);
        return this;
    }

    public void setInventoryType(FixedAssetInventoryType inventoryType) {
        this.inventoryType = inventoryType;
    }

    public FixedAssetInventoryStatus getStatus() {
        return this.status;
    }

    public FixedAssetInventory status(FixedAssetInventoryStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(FixedAssetInventoryStatus status) {
        this.status = status;
    }

    public String getScopeDescription() {
        return this.scopeDescription;
    }

    public FixedAssetInventory scopeDescription(String scopeDescription) {
        this.setScopeDescription(scopeDescription);
        return this;
    }

    public void setScopeDescription(String scopeDescription) {
        this.scopeDescription = scopeDescription;
    }

    public LocalDate getInventoryDate() {
        return this.inventoryDate;
    }

    public FixedAssetInventory inventoryDate(LocalDate inventoryDate) {
        this.setInventoryDate(inventoryDate);
        return this;
    }

    public void setInventoryDate(LocalDate inventoryDate) {
        this.inventoryDate = inventoryDate;
    }

    public ZonedDateTime getPlannedStart() {
        return this.plannedStart;
    }

    public FixedAssetInventory plannedStart(ZonedDateTime plannedStart) {
        this.setPlannedStart(plannedStart);
        return this;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedFinish() {
        return this.plannedFinish;
    }

    public FixedAssetInventory plannedFinish(ZonedDateTime plannedFinish) {
        this.setPlannedFinish(plannedFinish);
        return this;
    }

    public void setPlannedFinish(ZonedDateTime plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public ZonedDateTime getStartedAt() {
        return this.startedAt;
    }

    public FixedAssetInventory startedAt(ZonedDateTime startedAt) {
        this.setStartedAt(startedAt);
        return this;
    }

    public void setStartedAt(ZonedDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public ZonedDateTime getSubmittedAt() {
        return this.submittedAt;
    }

    public FixedAssetInventory submittedAt(ZonedDateTime submittedAt) {
        this.setSubmittedAt(submittedAt);
        return this;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public ZonedDateTime getApprovedAt() {
        return this.approvedAt;
    }

    public FixedAssetInventory approvedAt(ZonedDateTime approvedAt) {
        this.setApprovedAt(approvedAt);
        return this;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public ZonedDateTime getClosedAt() {
        return this.closedAt;
    }

    public FixedAssetInventory closedAt(ZonedDateTime closedAt) {
        this.setClosedAt(closedAt);
        return this;
    }

    public void setClosedAt(ZonedDateTime closedAt) {
        this.closedAt = closedAt;
    }

    public Boolean getIncludeDisposedAssets() {
        return this.includeDisposedAssets;
    }

    public FixedAssetInventory includeDisposedAssets(Boolean includeDisposedAssets) {
        this.setIncludeDisposedAssets(includeDisposedAssets);
        return this;
    }

    public void setIncludeDisposedAssets(Boolean includeDisposedAssets) {
        this.includeDisposedAssets = includeDisposedAssets;
    }

    public String getMemo() {
        return this.memo;
    }

    public FixedAssetInventory memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public FixedAssetInventory createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public FixedAssetInventory createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public FixedAssetInventory lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public FixedAssetInventory lastModifiedDate(Instant lastModifiedDate) {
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

    public FixedAssetInventory setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getCoordinator() {
        return this.coordinator;
    }

    public void setCoordinator(OrganizationMember organizationMember) {
        this.coordinator = organizationMember;
    }

    public FixedAssetInventory coordinator(OrganizationMember organizationMember) {
        this.setCoordinator(organizationMember);
        return this;
    }

    public OrganizationMember getApprovedBy() {
        return this.approvedBy;
    }

    public void setApprovedBy(OrganizationMember organizationMember) {
        this.approvedBy = organizationMember;
    }

    public FixedAssetInventory approvedBy(OrganizationMember organizationMember) {
        this.setApprovedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FixedAssetInventory)) {
            return false;
        }
        return getId() != null && getId().equals(((FixedAssetInventory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAssetInventory{" +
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
            "}";
    }
}

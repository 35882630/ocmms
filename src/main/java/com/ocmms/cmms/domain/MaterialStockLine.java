package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MaterialStockLine.
 */
@Entity
@Table(name = "material_stock_line")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialStockLine extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "quantity", precision = 21, scale = 2, nullable = false)
    private BigDecimal quantity;

    @Column(name = "snapshot_quantity", precision = 21, scale = 2)
    private BigDecimal snapshotQuantity;

    @Column(name = "snapshot_revision")
    private Long snapshotRevision;

    @Column(name = "posted_delta", precision = 21, scale = 2)
    private BigDecimal postedDelta;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "originalDocument", "materialStockDocument" }, allowSetters = true)
    private MaterialStockDocument document;

    @ManyToOne(optional = false)
    @NotNull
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
    private MaterialInventory material;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "warehouse" }, allowSetters = true)
    private StockLocation location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "requester",
            "materialInventory",
            "currency",
            "purchaseRequestPriority",
            "purchaseRequestCategory",
            "supplier",
            "materialInstocks",
        },
        allowSetters = true
    )
    private ProcurementInformation procurement;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaterialStockLine id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public MaterialStockLine quantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSnapshotQuantity() {
        return this.snapshotQuantity;
    }

    public MaterialStockLine snapshotQuantity(BigDecimal snapshotQuantity) {
        this.setSnapshotQuantity(snapshotQuantity);
        return this;
    }

    public void setSnapshotQuantity(BigDecimal snapshotQuantity) {
        this.snapshotQuantity = snapshotQuantity;
    }

    public Long getSnapshotRevision() {
        return this.snapshotRevision;
    }

    public MaterialStockLine snapshotRevision(Long snapshotRevision) {
        this.setSnapshotRevision(snapshotRevision);
        return this;
    }

    public void setSnapshotRevision(Long snapshotRevision) {
        this.snapshotRevision = snapshotRevision;
    }

    public BigDecimal getPostedDelta() {
        return this.postedDelta;
    }

    public MaterialStockLine postedDelta(BigDecimal postedDelta) {
        this.setPostedDelta(postedDelta);
        return this;
    }

    public void setPostedDelta(BigDecimal postedDelta) {
        this.postedDelta = postedDelta;
    }

    // Inherited createdBy methods
    public MaterialStockLine createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public MaterialStockLine createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public MaterialStockLine lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public MaterialStockLine lastModifiedDate(Instant lastModifiedDate) {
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

    public MaterialStockLine setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MaterialStockDocument getDocument() {
        return this.document;
    }

    public void setDocument(MaterialStockDocument materialStockDocument) {
        this.document = materialStockDocument;
    }

    public MaterialStockLine document(MaterialStockDocument materialStockDocument) {
        this.setDocument(materialStockDocument);
        return this;
    }

    public MaterialInventory getMaterial() {
        return this.material;
    }

    public void setMaterial(MaterialInventory materialInventory) {
        this.material = materialInventory;
    }

    public MaterialStockLine material(MaterialInventory materialInventory) {
        this.setMaterial(materialInventory);
        return this;
    }

    public StockLocation getLocation() {
        return this.location;
    }

    public void setLocation(StockLocation stockLocation) {
        this.location = stockLocation;
    }

    public MaterialStockLine location(StockLocation stockLocation) {
        this.setLocation(stockLocation);
        return this;
    }

    public ProcurementInformation getProcurement() {
        return this.procurement;
    }

    public void setProcurement(ProcurementInformation procurementInformation) {
        this.procurement = procurementInformation;
    }

    public MaterialStockLine procurement(ProcurementInformation procurementInformation) {
        this.setProcurement(procurementInformation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialStockLine)) {
            return false;
        }
        return getId() != null && getId().equals(((MaterialStockLine) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialStockLine{" +
            "id=" + getId() +
            ", quantity=" + getQuantity() +
            ", snapshotQuantity=" + getSnapshotQuantity() +
            ", snapshotRevision=" + getSnapshotRevision() +
            ", postedDelta=" + getPostedDelta() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

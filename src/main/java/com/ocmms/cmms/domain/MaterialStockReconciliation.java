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
 * A MaterialStockReconciliation.
 */
@Entity
@Table(name = "material_stock_reconciliation")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialStockReconciliation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "entity_type", nullable = false)
    private String entityType;

    @NotNull
    @Column(name = "entity_id", nullable = false)
    private Long entityId;

    @NotNull
    @Column(name = "previous_value_known", nullable = false)
    private Boolean previousValueKnown;

    @Column(name = "previous_quantity", precision = 21, scale = 2)
    private BigDecimal previousQuantity;

    @NotNull
    @Column(name = "quantity", precision = 21, scale = 2, nullable = false)
    private BigDecimal quantity;

    @NotNull
    @Column(name = "reconciled_by", nullable = false)
    private String reconciledBy;

    @NotNull
    @Column(name = "reconciled_at", nullable = false)
    private Instant reconciledAt;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaterialStockReconciliation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntityType() {
        return this.entityType;
    }

    public MaterialStockReconciliation entityType(String entityType) {
        this.setEntityType(entityType);
        return this;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return this.entityId;
    }

    public MaterialStockReconciliation entityId(Long entityId) {
        this.setEntityId(entityId);
        return this;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public Boolean getPreviousValueKnown() {
        return this.previousValueKnown;
    }

    public MaterialStockReconciliation previousValueKnown(Boolean previousValueKnown) {
        this.setPreviousValueKnown(previousValueKnown);
        return this;
    }

    public void setPreviousValueKnown(Boolean previousValueKnown) {
        this.previousValueKnown = previousValueKnown;
    }

    public BigDecimal getPreviousQuantity() {
        return this.previousQuantity;
    }

    public MaterialStockReconciliation previousQuantity(BigDecimal previousQuantity) {
        this.setPreviousQuantity(previousQuantity);
        return this;
    }

    public void setPreviousQuantity(BigDecimal previousQuantity) {
        this.previousQuantity = previousQuantity;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public MaterialStockReconciliation quantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getReconciledBy() {
        return this.reconciledBy;
    }

    public MaterialStockReconciliation reconciledBy(String reconciledBy) {
        this.setReconciledBy(reconciledBy);
        return this;
    }

    public void setReconciledBy(String reconciledBy) {
        this.reconciledBy = reconciledBy;
    }

    public Instant getReconciledAt() {
        return this.reconciledAt;
    }

    public MaterialStockReconciliation reconciledAt(Instant reconciledAt) {
        this.setReconciledAt(reconciledAt);
        return this;
    }

    public void setReconciledAt(Instant reconciledAt) {
        this.reconciledAt = reconciledAt;
    }

    // Inherited createdBy methods
    public MaterialStockReconciliation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public MaterialStockReconciliation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public MaterialStockReconciliation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public MaterialStockReconciliation lastModifiedDate(Instant lastModifiedDate) {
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

    public MaterialStockReconciliation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialStockReconciliation)) {
            return false;
        }
        return getId() != null && getId().equals(((MaterialStockReconciliation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialStockReconciliation{" +
            "id=" + getId() +
            ", entityType='" + getEntityType() + "'" +
            ", entityId=" + getEntityId() +
            ", previousValueKnown='" + getPreviousValueKnown() + "'" +
            ", previousQuantity=" + getPreviousQuantity() +
            ", quantity=" + getQuantity() +
            ", reconciledBy='" + getReconciledBy() + "'" +
            ", reconciledAt='" + getReconciledAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

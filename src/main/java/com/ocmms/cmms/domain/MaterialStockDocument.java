package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MaterialStockDocument.
 */
@Entity
@Table(name = "material_stock_document")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialStockDocument extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "kind", nullable = false)
    private String kind;

    @NotNull
    @Column(name = "status", nullable = false)
    private String status;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @JsonIgnoreProperties(value = { "originalDocument", "materialStockDocument" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private MaterialStockDocument originalDocument;

    @JsonIgnoreProperties(value = { "originalDocument", "materialStockDocument" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "originalDocument")
    private MaterialStockDocument materialStockDocument;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaterialStockDocument id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKind() {
        return this.kind;
    }

    public MaterialStockDocument kind(String kind) {
        this.setKind(kind);
        return this;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public String getStatus() {
        return this.status;
    }

    public MaterialStockDocument status(String status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Inherited createdBy methods
    public MaterialStockDocument createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public MaterialStockDocument createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public MaterialStockDocument lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public MaterialStockDocument lastModifiedDate(Instant lastModifiedDate) {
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

    public MaterialStockDocument setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MaterialStockDocument getOriginalDocument() {
        return this.originalDocument;
    }

    public void setOriginalDocument(MaterialStockDocument materialStockDocument) {
        this.originalDocument = materialStockDocument;
    }

    public MaterialStockDocument originalDocument(MaterialStockDocument materialStockDocument) {
        this.setOriginalDocument(materialStockDocument);
        return this;
    }

    public MaterialStockDocument getMaterialStockDocument() {
        return this.materialStockDocument;
    }

    public void setMaterialStockDocument(MaterialStockDocument materialStockDocument) {
        if (this.materialStockDocument != null) {
            this.materialStockDocument.setOriginalDocument(null);
        }
        if (materialStockDocument != null) {
            materialStockDocument.setOriginalDocument(this);
        }
        this.materialStockDocument = materialStockDocument;
    }

    public MaterialStockDocument materialStockDocument(MaterialStockDocument materialStockDocument) {
        this.setMaterialStockDocument(materialStockDocument);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialStockDocument)) {
            return false;
        }
        return getId() != null && getId().equals(((MaterialStockDocument) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialStockDocument{" +
            "id=" + getId() +
            ", kind='" + getKind() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

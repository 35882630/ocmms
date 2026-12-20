package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.DocumentNodeType;
import com.ocmms.cmms.domain.enumeration.DocumentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A Document.
 */
@Entity
@Table(name = "document")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Document extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "document_code", nullable = false, unique = true)
    private String documentCode;

    @NotNull
    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "category")
    private String category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DocumentStatus status;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "node_type", nullable = false)
    private DocumentNodeType nodeType;

    @NotNull
    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @NotNull
    @Column(name = "current_version", nullable = false)
    private Integer currentVersion;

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
    @JsonIgnoreProperties(value = { "parent", "owner", "childrens", "workPermits" }, allowSetters = true)
    private Document parent;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parent")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "parent", "owner", "childrens", "workPermits" }, allowSetters = true)
    private Set<Document> childrens = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "supportingDocumentses")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "requester",
            "functionalLocation",
            "equipment",
            "supportingDocumentses",
            "hotWorkPermit",
            "confinedSpacePermit",
            "workAtHeightPermit",
            "electricalWorkPermit",
            "excavationPermit",
            "lowTemperatureWorkPermit",
            "radiationWorkPermit",
            "liftingWorkPermit",
        },
        allowSetters = true
    )
    private Set<WorkPermit> workPermits = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Document id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocumentCode() {
        return this.documentCode;
    }

    public Document documentCode(String documentCode) {
        this.setDocumentCode(documentCode);
        return this;
    }

    public void setDocumentCode(String documentCode) {
        this.documentCode = documentCode;
    }

    public String getTitle() {
        return this.title;
    }

    public Document title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public Document description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return this.category;
    }

    public Document category(String category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public DocumentStatus getStatus() {
        return this.status;
    }

    public Document status(DocumentStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(DocumentStatus status) {
        this.status = status;
    }

    public DocumentNodeType getNodeType() {
        return this.nodeType;
    }

    public Document nodeType(DocumentNodeType nodeType) {
        this.setNodeType(nodeType);
        return this;
    }

    public void setNodeType(DocumentNodeType nodeType) {
        this.nodeType = nodeType;
    }

    public Integer getSortOrder() {
        return this.sortOrder;
    }

    public Document sortOrder(Integer sortOrder) {
        this.setSortOrder(sortOrder);
        return this;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Integer getCurrentVersion() {
        return this.currentVersion;
    }

    public Document currentVersion(Integer currentVersion) {
        this.setCurrentVersion(currentVersion);
        return this;
    }

    public void setCurrentVersion(Integer currentVersion) {
        this.currentVersion = currentVersion;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public Document createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public Document createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public Document lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public Document lastModifiedDate(Instant lastModifiedDate) {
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

    public Document setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Document getParent() {
        return this.parent;
    }

    public void setParent(Document document) {
        this.parent = document;
    }

    public Document parent(Document document) {
        this.setParent(document);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public Document owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public Set<Document> getChildrens() {
        return this.childrens;
    }

    public void setChildrens(Set<Document> documents) {
        if (this.childrens != null) {
            this.childrens.forEach(i -> i.setParent(null));
        }
        if (documents != null) {
            documents.forEach(i -> i.setParent(this));
        }
        this.childrens = documents;
    }

    public Document childrens(Set<Document> documents) {
        this.setChildrens(documents);
        return this;
    }

    public Document addChildren(Document document) {
        this.childrens.add(document);
        document.setParent(this);
        return this;
    }

    public Document removeChildren(Document document) {
        this.childrens.remove(document);
        document.setParent(null);
        return this;
    }

    public Set<WorkPermit> getWorkPermits() {
        return this.workPermits;
    }

    public void setWorkPermits(Set<WorkPermit> workPermits) {
        if (this.workPermits != null) {
            this.workPermits.forEach(i -> i.removeSupportingDocuments(this));
        }
        if (workPermits != null) {
            workPermits.forEach(i -> i.addSupportingDocuments(this));
        }
        this.workPermits = workPermits;
    }

    public Document workPermits(Set<WorkPermit> workPermits) {
        this.setWorkPermits(workPermits);
        return this;
    }

    public Document addWorkPermit(WorkPermit workPermit) {
        this.workPermits.add(workPermit);
        workPermit.getSupportingDocumentses().add(this);
        return this;
    }

    public Document removeWorkPermit(WorkPermit workPermit) {
        this.workPermits.remove(workPermit);
        workPermit.getSupportingDocumentses().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Document)) {
            return false;
        }
        return getId() != null && getId().equals(((Document) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Document{" +
            "id=" + getId() +
            ", documentCode='" + getDocumentCode() + "'" +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", category='" + getCategory() + "'" +
            ", status='" + getStatus() + "'" +
            ", nodeType='" + getNodeType() + "'" +
            ", sortOrder=" + getSortOrder() +
            ", currentVersion=" + getCurrentVersion() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

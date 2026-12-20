package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.DocumentVersionChangeType;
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
 * A DocumentVersion.
 */
@Entity
@Table(name = "document_version")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentVersion extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "version_number", nullable = false)
    private Integer versionNumber;

    @Column(name = "version_label")
    private String versionLabel;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "change_type", nullable = false)
    private DocumentVersionChangeType changeType;

    @Column(name = "previous_version_number")
    private Integer previousVersionNumber;

    @NotNull
    @Column(name = "original_file_name", nullable = false)
    private String originalFileName;

    @NotNull
    @Column(name = "storage_key", nullable = false, unique = true)
    private String storageKey;

    @NotNull
    @Column(name = "content_type", nullable = false)
    private String contentType;

    @NotNull
    @Column(name = "size_bytes", nullable = false)
    private Long sizeBytes;

    @NotNull
    @Column(name = "sha_256", nullable = false)
    private String sha256;

    @Column(name = "change_summary")
    private String changeSummary;

    @NotNull
    @Column(name = "created_at", nullable = false)
    private ZonedDateTime createdAt;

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
    @JsonIgnoreProperties(value = { "parent", "owner", "childrens", "workPermits" }, allowSetters = true)
    private Document document;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember uploadedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DocumentVersion id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getVersionNumber() {
        return this.versionNumber;
    }

    public DocumentVersion versionNumber(Integer versionNumber) {
        this.setVersionNumber(versionNumber);
        return this;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public String getVersionLabel() {
        return this.versionLabel;
    }

    public DocumentVersion versionLabel(String versionLabel) {
        this.setVersionLabel(versionLabel);
        return this;
    }

    public void setVersionLabel(String versionLabel) {
        this.versionLabel = versionLabel;
    }

    public DocumentVersionChangeType getChangeType() {
        return this.changeType;
    }

    public DocumentVersion changeType(DocumentVersionChangeType changeType) {
        this.setChangeType(changeType);
        return this;
    }

    public void setChangeType(DocumentVersionChangeType changeType) {
        this.changeType = changeType;
    }

    public Integer getPreviousVersionNumber() {
        return this.previousVersionNumber;
    }

    public DocumentVersion previousVersionNumber(Integer previousVersionNumber) {
        this.setPreviousVersionNumber(previousVersionNumber);
        return this;
    }

    public void setPreviousVersionNumber(Integer previousVersionNumber) {
        this.previousVersionNumber = previousVersionNumber;
    }

    public String getOriginalFileName() {
        return this.originalFileName;
    }

    public DocumentVersion originalFileName(String originalFileName) {
        this.setOriginalFileName(originalFileName);
        return this;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getStorageKey() {
        return this.storageKey;
    }

    public DocumentVersion storageKey(String storageKey) {
        this.setStorageKey(storageKey);
        return this;
    }

    public void setStorageKey(String storageKey) {
        this.storageKey = storageKey;
    }

    public String getContentType() {
        return this.contentType;
    }

    public DocumentVersion contentType(String contentType) {
        this.setContentType(contentType);
        return this;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    public DocumentVersion sizeBytes(Long sizeBytes) {
        this.setSizeBytes(sizeBytes);
        return this;
    }

    public void setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
    }

    public String getSha256() {
        return this.sha256;
    }

    public DocumentVersion sha256(String sha256) {
        this.setSha256(sha256);
        return this;
    }

    public void setSha256(String sha256) {
        this.sha256 = sha256;
    }

    public String getChangeSummary() {
        return this.changeSummary;
    }

    public DocumentVersion changeSummary(String changeSummary) {
        this.setChangeSummary(changeSummary);
        return this;
    }

    public void setChangeSummary(String changeSummary) {
        this.changeSummary = changeSummary;
    }

    public ZonedDateTime getCreatedAt() {
        return this.createdAt;
    }

    public DocumentVersion createdAt(ZonedDateTime createdAt) {
        this.setCreatedAt(createdAt);
        return this;
    }

    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public DocumentVersion createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public DocumentVersion createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public DocumentVersion lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public DocumentVersion lastModifiedDate(Instant lastModifiedDate) {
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

    public DocumentVersion setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Document getDocument() {
        return this.document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public DocumentVersion document(Document document) {
        this.setDocument(document);
        return this;
    }

    public OrganizationMember getUploadedBy() {
        return this.uploadedBy;
    }

    public void setUploadedBy(OrganizationMember organizationMember) {
        this.uploadedBy = organizationMember;
    }

    public DocumentVersion uploadedBy(OrganizationMember organizationMember) {
        this.setUploadedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentVersion)) {
            return false;
        }
        return getId() != null && getId().equals(((DocumentVersion) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentVersion{" +
            "id=" + getId() +
            ", versionNumber=" + getVersionNumber() +
            ", versionLabel='" + getVersionLabel() + "'" +
            ", changeType='" + getChangeType() + "'" +
            ", previousVersionNumber=" + getPreviousVersionNumber() +
            ", originalFileName='" + getOriginalFileName() + "'" +
            ", storageKey='" + getStorageKey() + "'" +
            ", contentType='" + getContentType() + "'" +
            ", sizeBytes=" + getSizeBytes() +
            ", sha256='" + getSha256() + "'" +
            ", changeSummary='" + getChangeSummary() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

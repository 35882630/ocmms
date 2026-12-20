package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.DocumentChangeType;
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
 * A DocumentChange.
 */
@Entity
@Table(name = "document_change")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentChange extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "change_type", nullable = false)
    private DocumentChangeType changeType;

    @NotNull
    @Column(name = "changed_at", nullable = false)
    private ZonedDateTime changedAt;

    @NotNull
    @Column(name = "summary", nullable = false)
    private String summary;

    @Column(name = "changed_fields")
    private String changedFields;

    @Column(name = "previous_title")
    private String previousTitle;

    @Column(name = "current_title")
    private String currentTitle;

    @Column(name = "previous_parent_code")
    private String previousParentCode;

    @Column(name = "current_parent_code")
    private String currentParentCode;

    @Column(name = "previous_version_number")
    private Integer previousVersionNumber;

    @Column(name = "current_version_number")
    private Integer currentVersionNumber;

    @Column(name = "previous_content_hash")
    private String previousContentHash;

    @Column(name = "current_content_hash")
    private String currentContentHash;

    @Lob
    @Column(name = "before_metadata")
    private String beforeMetadata;

    @Lob
    @Column(name = "after_metadata")
    private String afterMetadata;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "document", "uploadedBy" }, allowSetters = true)
    private DocumentVersion documentVersion;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember changedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DocumentChange id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DocumentChangeType getChangeType() {
        return this.changeType;
    }

    public DocumentChange changeType(DocumentChangeType changeType) {
        this.setChangeType(changeType);
        return this;
    }

    public void setChangeType(DocumentChangeType changeType) {
        this.changeType = changeType;
    }

    public ZonedDateTime getChangedAt() {
        return this.changedAt;
    }

    public DocumentChange changedAt(ZonedDateTime changedAt) {
        this.setChangedAt(changedAt);
        return this;
    }

    public void setChangedAt(ZonedDateTime changedAt) {
        this.changedAt = changedAt;
    }

    public String getSummary() {
        return this.summary;
    }

    public DocumentChange summary(String summary) {
        this.setSummary(summary);
        return this;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getChangedFields() {
        return this.changedFields;
    }

    public DocumentChange changedFields(String changedFields) {
        this.setChangedFields(changedFields);
        return this;
    }

    public void setChangedFields(String changedFields) {
        this.changedFields = changedFields;
    }

    public String getPreviousTitle() {
        return this.previousTitle;
    }

    public DocumentChange previousTitle(String previousTitle) {
        this.setPreviousTitle(previousTitle);
        return this;
    }

    public void setPreviousTitle(String previousTitle) {
        this.previousTitle = previousTitle;
    }

    public String getCurrentTitle() {
        return this.currentTitle;
    }

    public DocumentChange currentTitle(String currentTitle) {
        this.setCurrentTitle(currentTitle);
        return this;
    }

    public void setCurrentTitle(String currentTitle) {
        this.currentTitle = currentTitle;
    }

    public String getPreviousParentCode() {
        return this.previousParentCode;
    }

    public DocumentChange previousParentCode(String previousParentCode) {
        this.setPreviousParentCode(previousParentCode);
        return this;
    }

    public void setPreviousParentCode(String previousParentCode) {
        this.previousParentCode = previousParentCode;
    }

    public String getCurrentParentCode() {
        return this.currentParentCode;
    }

    public DocumentChange currentParentCode(String currentParentCode) {
        this.setCurrentParentCode(currentParentCode);
        return this;
    }

    public void setCurrentParentCode(String currentParentCode) {
        this.currentParentCode = currentParentCode;
    }

    public Integer getPreviousVersionNumber() {
        return this.previousVersionNumber;
    }

    public DocumentChange previousVersionNumber(Integer previousVersionNumber) {
        this.setPreviousVersionNumber(previousVersionNumber);
        return this;
    }

    public void setPreviousVersionNumber(Integer previousVersionNumber) {
        this.previousVersionNumber = previousVersionNumber;
    }

    public Integer getCurrentVersionNumber() {
        return this.currentVersionNumber;
    }

    public DocumentChange currentVersionNumber(Integer currentVersionNumber) {
        this.setCurrentVersionNumber(currentVersionNumber);
        return this;
    }

    public void setCurrentVersionNumber(Integer currentVersionNumber) {
        this.currentVersionNumber = currentVersionNumber;
    }

    public String getPreviousContentHash() {
        return this.previousContentHash;
    }

    public DocumentChange previousContentHash(String previousContentHash) {
        this.setPreviousContentHash(previousContentHash);
        return this;
    }

    public void setPreviousContentHash(String previousContentHash) {
        this.previousContentHash = previousContentHash;
    }

    public String getCurrentContentHash() {
        return this.currentContentHash;
    }

    public DocumentChange currentContentHash(String currentContentHash) {
        this.setCurrentContentHash(currentContentHash);
        return this;
    }

    public void setCurrentContentHash(String currentContentHash) {
        this.currentContentHash = currentContentHash;
    }

    public String getBeforeMetadata() {
        return this.beforeMetadata;
    }

    public DocumentChange beforeMetadata(String beforeMetadata) {
        this.setBeforeMetadata(beforeMetadata);
        return this;
    }

    public void setBeforeMetadata(String beforeMetadata) {
        this.beforeMetadata = beforeMetadata;
    }

    public String getAfterMetadata() {
        return this.afterMetadata;
    }

    public DocumentChange afterMetadata(String afterMetadata) {
        this.setAfterMetadata(afterMetadata);
        return this;
    }

    public void setAfterMetadata(String afterMetadata) {
        this.afterMetadata = afterMetadata;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public DocumentChange createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public DocumentChange createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public DocumentChange lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public DocumentChange lastModifiedDate(Instant lastModifiedDate) {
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

    public DocumentChange setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Document getDocument() {
        return this.document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public DocumentChange document(Document document) {
        this.setDocument(document);
        return this;
    }

    public DocumentVersion getDocumentVersion() {
        return this.documentVersion;
    }

    public void setDocumentVersion(DocumentVersion documentVersion) {
        this.documentVersion = documentVersion;
    }

    public DocumentChange documentVersion(DocumentVersion documentVersion) {
        this.setDocumentVersion(documentVersion);
        return this;
    }

    public OrganizationMember getChangedBy() {
        return this.changedBy;
    }

    public void setChangedBy(OrganizationMember organizationMember) {
        this.changedBy = organizationMember;
    }

    public DocumentChange changedBy(OrganizationMember organizationMember) {
        this.setChangedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentChange)) {
            return false;
        }
        return getId() != null && getId().equals(((DocumentChange) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentChange{" +
            "id=" + getId() +
            ", changeType='" + getChangeType() + "'" +
            ", changedAt='" + getChangedAt() + "'" +
            ", summary='" + getSummary() + "'" +
            ", changedFields='" + getChangedFields() + "'" +
            ", previousTitle='" + getPreviousTitle() + "'" +
            ", currentTitle='" + getCurrentTitle() + "'" +
            ", previousParentCode='" + getPreviousParentCode() + "'" +
            ", currentParentCode='" + getCurrentParentCode() + "'" +
            ", previousVersionNumber=" + getPreviousVersionNumber() +
            ", currentVersionNumber=" + getCurrentVersionNumber() +
            ", previousContentHash='" + getPreviousContentHash() + "'" +
            ", currentContentHash='" + getCurrentContentHash() + "'" +
            ", beforeMetadata='" + getBeforeMetadata() + "'" +
            ", afterMetadata='" + getAfterMetadata() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

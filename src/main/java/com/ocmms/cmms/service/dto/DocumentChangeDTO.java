package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.DocumentChangeType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DocumentChange} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentChangeDTO implements Serializable {

    private Long id;

    @NotNull
    private DocumentChangeType changeType;

    @NotNull
    private ZonedDateTime changedAt;

    @NotNull
    private String summary;

    private String changedFields;

    private String previousTitle;

    private String currentTitle;

    private String previousParentCode;

    private String currentParentCode;

    private Integer previousVersionNumber;

    private Integer currentVersionNumber;

    private String previousContentHash;

    private String currentContentHash;

    @Lob
    private String beforeMetadata;

    @Lob
    private String afterMetadata;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private DocumentDTO document;

    private DocumentVersionDTO documentVersion;

    @NotNull
    private OrganizationMemberDTO changedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DocumentChangeType getChangeType() {
        return changeType;
    }

    public void setChangeType(DocumentChangeType changeType) {
        this.changeType = changeType;
    }

    public ZonedDateTime getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(ZonedDateTime changedAt) {
        this.changedAt = changedAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getChangedFields() {
        return changedFields;
    }

    public void setChangedFields(String changedFields) {
        this.changedFields = changedFields;
    }

    public String getPreviousTitle() {
        return previousTitle;
    }

    public void setPreviousTitle(String previousTitle) {
        this.previousTitle = previousTitle;
    }

    public String getCurrentTitle() {
        return currentTitle;
    }

    public void setCurrentTitle(String currentTitle) {
        this.currentTitle = currentTitle;
    }

    public String getPreviousParentCode() {
        return previousParentCode;
    }

    public void setPreviousParentCode(String previousParentCode) {
        this.previousParentCode = previousParentCode;
    }

    public String getCurrentParentCode() {
        return currentParentCode;
    }

    public void setCurrentParentCode(String currentParentCode) {
        this.currentParentCode = currentParentCode;
    }

    public Integer getPreviousVersionNumber() {
        return previousVersionNumber;
    }

    public void setPreviousVersionNumber(Integer previousVersionNumber) {
        this.previousVersionNumber = previousVersionNumber;
    }

    public Integer getCurrentVersionNumber() {
        return currentVersionNumber;
    }

    public void setCurrentVersionNumber(Integer currentVersionNumber) {
        this.currentVersionNumber = currentVersionNumber;
    }

    public String getPreviousContentHash() {
        return previousContentHash;
    }

    public void setPreviousContentHash(String previousContentHash) {
        this.previousContentHash = previousContentHash;
    }

    public String getCurrentContentHash() {
        return currentContentHash;
    }

    public void setCurrentContentHash(String currentContentHash) {
        this.currentContentHash = currentContentHash;
    }

    public String getBeforeMetadata() {
        return beforeMetadata;
    }

    public void setBeforeMetadata(String beforeMetadata) {
        this.beforeMetadata = beforeMetadata;
    }

    public String getAfterMetadata() {
        return afterMetadata;
    }

    public void setAfterMetadata(String afterMetadata) {
        this.afterMetadata = afterMetadata;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public DocumentDTO getDocument() {
        return document;
    }

    public void setDocument(DocumentDTO document) {
        this.document = document;
    }

    public DocumentVersionDTO getDocumentVersion() {
        return documentVersion;
    }

    public void setDocumentVersion(DocumentVersionDTO documentVersion) {
        this.documentVersion = documentVersion;
    }

    public OrganizationMemberDTO getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(OrganizationMemberDTO changedBy) {
        this.changedBy = changedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentChangeDTO)) {
            return false;
        }

        DocumentChangeDTO documentChangeDTO = (DocumentChangeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, documentChangeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentChangeDTO{" +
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
            ", document=" + getDocument() +
            ", documentVersion=" + getDocumentVersion() +
            ", changedBy=" + getChangedBy() +
            "}";
    }
}

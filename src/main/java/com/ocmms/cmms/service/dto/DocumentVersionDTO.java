package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.DocumentVersionChangeType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DocumentVersion} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentVersionDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer versionNumber;

    private String versionLabel;

    @NotNull
    private DocumentVersionChangeType changeType;

    private Integer previousVersionNumber;

    @NotNull
    private String originalFileName;

    @NotNull
    private String storageKey;

    @NotNull
    private String contentType;

    @NotNull
    private Long sizeBytes;

    @NotNull
    private String sha256;

    private String changeSummary;

    @NotNull
    private ZonedDateTime createdAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private DocumentDTO document;

    @NotNull
    private OrganizationMemberDTO uploadedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public String getVersionLabel() {
        return versionLabel;
    }

    public void setVersionLabel(String versionLabel) {
        this.versionLabel = versionLabel;
    }

    public DocumentVersionChangeType getChangeType() {
        return changeType;
    }

    public void setChangeType(DocumentVersionChangeType changeType) {
        this.changeType = changeType;
    }

    public Integer getPreviousVersionNumber() {
        return previousVersionNumber;
    }

    public void setPreviousVersionNumber(Integer previousVersionNumber) {
        this.previousVersionNumber = previousVersionNumber;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getStorageKey() {
        return storageKey;
    }

    public void setStorageKey(String storageKey) {
        this.storageKey = storageKey;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Long getSizeBytes() {
        return sizeBytes;
    }

    public void setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
    }

    public String getSha256() {
        return sha256;
    }

    public void setSha256(String sha256) {
        this.sha256 = sha256;
    }

    public String getChangeSummary() {
        return changeSummary;
    }

    public void setChangeSummary(String changeSummary) {
        this.changeSummary = changeSummary;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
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

    public OrganizationMemberDTO getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(OrganizationMemberDTO uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentVersionDTO)) {
            return false;
        }

        DocumentVersionDTO documentVersionDTO = (DocumentVersionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, documentVersionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentVersionDTO{" +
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
            ", document=" + getDocument() +
            ", uploadedBy=" + getUploadedBy() +
            "}";
    }
}

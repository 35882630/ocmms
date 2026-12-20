package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.DocumentVersionChangeType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.DocumentVersion} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.DocumentVersionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /document-versions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentVersionCriteria implements Serializable, Criteria {

    /**
     * Class for filtering DocumentVersionChangeType
     */
    public static class DocumentVersionChangeTypeFilter extends Filter<DocumentVersionChangeType> {

        public DocumentVersionChangeTypeFilter() {}

        public DocumentVersionChangeTypeFilter(DocumentVersionChangeTypeFilter filter) {
            super(filter);
        }

        @Override
        public DocumentVersionChangeTypeFilter copy() {
            return new DocumentVersionChangeTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter versionNumber;

    private StringFilter versionLabel;

    private DocumentVersionChangeTypeFilter changeType;

    private IntegerFilter previousVersionNumber;

    private StringFilter originalFileName;

    private StringFilter storageKey;

    private StringFilter contentType;

    private LongFilter sizeBytes;

    private StringFilter sha256;

    private StringFilter changeSummary;

    private ZonedDateTimeFilter createdAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter documentId;

    private LongFilter uploadedById;

    private Boolean distinct;

    public DocumentVersionCriteria() {}

    public DocumentVersionCriteria(DocumentVersionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.versionNumber = other.optionalVersionNumber().map(IntegerFilter::copy).orElse(null);
        this.versionLabel = other.optionalVersionLabel().map(StringFilter::copy).orElse(null);
        this.changeType = other.optionalChangeType().map(DocumentVersionChangeTypeFilter::copy).orElse(null);
        this.previousVersionNumber = other.optionalPreviousVersionNumber().map(IntegerFilter::copy).orElse(null);
        this.originalFileName = other.optionalOriginalFileName().map(StringFilter::copy).orElse(null);
        this.storageKey = other.optionalStorageKey().map(StringFilter::copy).orElse(null);
        this.contentType = other.optionalContentType().map(StringFilter::copy).orElse(null);
        this.sizeBytes = other.optionalSizeBytes().map(LongFilter::copy).orElse(null);
        this.sha256 = other.optionalSha256().map(StringFilter::copy).orElse(null);
        this.changeSummary = other.optionalChangeSummary().map(StringFilter::copy).orElse(null);
        this.createdAt = other.optionalCreatedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.documentId = other.optionalDocumentId().map(LongFilter::copy).orElse(null);
        this.uploadedById = other.optionalUploadedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DocumentVersionCriteria copy() {
        return new DocumentVersionCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public IntegerFilter getVersionNumber() {
        return versionNumber;
    }

    public Optional<IntegerFilter> optionalVersionNumber() {
        return Optional.ofNullable(versionNumber);
    }

    public IntegerFilter versionNumber() {
        if (versionNumber == null) {
            setVersionNumber(new IntegerFilter());
        }
        return versionNumber;
    }

    public void setVersionNumber(IntegerFilter versionNumber) {
        this.versionNumber = versionNumber;
    }

    public StringFilter getVersionLabel() {
        return versionLabel;
    }

    public Optional<StringFilter> optionalVersionLabel() {
        return Optional.ofNullable(versionLabel);
    }

    public StringFilter versionLabel() {
        if (versionLabel == null) {
            setVersionLabel(new StringFilter());
        }
        return versionLabel;
    }

    public void setVersionLabel(StringFilter versionLabel) {
        this.versionLabel = versionLabel;
    }

    public DocumentVersionChangeTypeFilter getChangeType() {
        return changeType;
    }

    public Optional<DocumentVersionChangeTypeFilter> optionalChangeType() {
        return Optional.ofNullable(changeType);
    }

    public DocumentVersionChangeTypeFilter changeType() {
        if (changeType == null) {
            setChangeType(new DocumentVersionChangeTypeFilter());
        }
        return changeType;
    }

    public void setChangeType(DocumentVersionChangeTypeFilter changeType) {
        this.changeType = changeType;
    }

    public IntegerFilter getPreviousVersionNumber() {
        return previousVersionNumber;
    }

    public Optional<IntegerFilter> optionalPreviousVersionNumber() {
        return Optional.ofNullable(previousVersionNumber);
    }

    public IntegerFilter previousVersionNumber() {
        if (previousVersionNumber == null) {
            setPreviousVersionNumber(new IntegerFilter());
        }
        return previousVersionNumber;
    }

    public void setPreviousVersionNumber(IntegerFilter previousVersionNumber) {
        this.previousVersionNumber = previousVersionNumber;
    }

    public StringFilter getOriginalFileName() {
        return originalFileName;
    }

    public Optional<StringFilter> optionalOriginalFileName() {
        return Optional.ofNullable(originalFileName);
    }

    public StringFilter originalFileName() {
        if (originalFileName == null) {
            setOriginalFileName(new StringFilter());
        }
        return originalFileName;
    }

    public void setOriginalFileName(StringFilter originalFileName) {
        this.originalFileName = originalFileName;
    }

    public StringFilter getStorageKey() {
        return storageKey;
    }

    public Optional<StringFilter> optionalStorageKey() {
        return Optional.ofNullable(storageKey);
    }

    public StringFilter storageKey() {
        if (storageKey == null) {
            setStorageKey(new StringFilter());
        }
        return storageKey;
    }

    public void setStorageKey(StringFilter storageKey) {
        this.storageKey = storageKey;
    }

    public StringFilter getContentType() {
        return contentType;
    }

    public Optional<StringFilter> optionalContentType() {
        return Optional.ofNullable(contentType);
    }

    public StringFilter contentType() {
        if (contentType == null) {
            setContentType(new StringFilter());
        }
        return contentType;
    }

    public void setContentType(StringFilter contentType) {
        this.contentType = contentType;
    }

    public LongFilter getSizeBytes() {
        return sizeBytes;
    }

    public Optional<LongFilter> optionalSizeBytes() {
        return Optional.ofNullable(sizeBytes);
    }

    public LongFilter sizeBytes() {
        if (sizeBytes == null) {
            setSizeBytes(new LongFilter());
        }
        return sizeBytes;
    }

    public void setSizeBytes(LongFilter sizeBytes) {
        this.sizeBytes = sizeBytes;
    }

    public StringFilter getSha256() {
        return sha256;
    }

    public Optional<StringFilter> optionalSha256() {
        return Optional.ofNullable(sha256);
    }

    public StringFilter sha256() {
        if (sha256 == null) {
            setSha256(new StringFilter());
        }
        return sha256;
    }

    public void setSha256(StringFilter sha256) {
        this.sha256 = sha256;
    }

    public StringFilter getChangeSummary() {
        return changeSummary;
    }

    public Optional<StringFilter> optionalChangeSummary() {
        return Optional.ofNullable(changeSummary);
    }

    public StringFilter changeSummary() {
        if (changeSummary == null) {
            setChangeSummary(new StringFilter());
        }
        return changeSummary;
    }

    public void setChangeSummary(StringFilter changeSummary) {
        this.changeSummary = changeSummary;
    }

    public ZonedDateTimeFilter getCreatedAt() {
        return createdAt;
    }

    public Optional<ZonedDateTimeFilter> optionalCreatedAt() {
        return Optional.ofNullable(createdAt);
    }

    public ZonedDateTimeFilter createdAt() {
        if (createdAt == null) {
            setCreatedAt(new ZonedDateTimeFilter());
        }
        return createdAt;
    }

    public void setCreatedAt(ZonedDateTimeFilter createdAt) {
        this.createdAt = createdAt;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getDocumentId() {
        return documentId;
    }

    public Optional<LongFilter> optionalDocumentId() {
        return Optional.ofNullable(documentId);
    }

    public LongFilter documentId() {
        if (documentId == null) {
            setDocumentId(new LongFilter());
        }
        return documentId;
    }

    public void setDocumentId(LongFilter documentId) {
        this.documentId = documentId;
    }

    public LongFilter getUploadedById() {
        return uploadedById;
    }

    public Optional<LongFilter> optionalUploadedById() {
        return Optional.ofNullable(uploadedById);
    }

    public LongFilter uploadedById() {
        if (uploadedById == null) {
            setUploadedById(new LongFilter());
        }
        return uploadedById;
    }

    public void setUploadedById(LongFilter uploadedById) {
        this.uploadedById = uploadedById;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final DocumentVersionCriteria that = (DocumentVersionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(versionNumber, that.versionNumber) &&
            Objects.equals(versionLabel, that.versionLabel) &&
            Objects.equals(changeType, that.changeType) &&
            Objects.equals(previousVersionNumber, that.previousVersionNumber) &&
            Objects.equals(originalFileName, that.originalFileName) &&
            Objects.equals(storageKey, that.storageKey) &&
            Objects.equals(contentType, that.contentType) &&
            Objects.equals(sizeBytes, that.sizeBytes) &&
            Objects.equals(sha256, that.sha256) &&
            Objects.equals(changeSummary, that.changeSummary) &&
            Objects.equals(createdAt, that.createdAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(documentId, that.documentId) &&
            Objects.equals(uploadedById, that.uploadedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            versionNumber,
            versionLabel,
            changeType,
            previousVersionNumber,
            originalFileName,
            storageKey,
            contentType,
            sizeBytes,
            sha256,
            changeSummary,
            createdAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            documentId,
            uploadedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentVersionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalVersionNumber().map(f -> "versionNumber=" + f + ", ").orElse("") +
            optionalVersionLabel().map(f -> "versionLabel=" + f + ", ").orElse("") +
            optionalChangeType().map(f -> "changeType=" + f + ", ").orElse("") +
            optionalPreviousVersionNumber().map(f -> "previousVersionNumber=" + f + ", ").orElse("") +
            optionalOriginalFileName().map(f -> "originalFileName=" + f + ", ").orElse("") +
            optionalStorageKey().map(f -> "storageKey=" + f + ", ").orElse("") +
            optionalContentType().map(f -> "contentType=" + f + ", ").orElse("") +
            optionalSizeBytes().map(f -> "sizeBytes=" + f + ", ").orElse("") +
            optionalSha256().map(f -> "sha256=" + f + ", ").orElse("") +
            optionalChangeSummary().map(f -> "changeSummary=" + f + ", ").orElse("") +
            optionalCreatedAt().map(f -> "createdAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDocumentId().map(f -> "documentId=" + f + ", ").orElse("") +
            optionalUploadedById().map(f -> "uploadedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

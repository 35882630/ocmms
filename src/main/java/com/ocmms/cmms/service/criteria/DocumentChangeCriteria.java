package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.DocumentChangeType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.DocumentChange} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.DocumentChangeResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /document-changes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentChangeCriteria implements Serializable, Criteria {

    /**
     * Class for filtering DocumentChangeType
     */
    public static class DocumentChangeTypeFilter extends Filter<DocumentChangeType> {

        public DocumentChangeTypeFilter() {}

        public DocumentChangeTypeFilter(DocumentChangeTypeFilter filter) {
            super(filter);
        }

        @Override
        public DocumentChangeTypeFilter copy() {
            return new DocumentChangeTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private DocumentChangeTypeFilter changeType;

    private ZonedDateTimeFilter changedAt;

    private StringFilter summary;

    private StringFilter changedFields;

    private StringFilter previousTitle;

    private StringFilter currentTitle;

    private StringFilter previousParentCode;

    private StringFilter currentParentCode;

    private IntegerFilter previousVersionNumber;

    private IntegerFilter currentVersionNumber;

    private StringFilter previousContentHash;

    private StringFilter currentContentHash;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter documentId;

    private LongFilter documentVersionId;

    private LongFilter changedById;

    private Boolean distinct;

    public DocumentChangeCriteria() {}

    public DocumentChangeCriteria(DocumentChangeCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.changeType = other.optionalChangeType().map(DocumentChangeTypeFilter::copy).orElse(null);
        this.changedAt = other.optionalChangedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.summary = other.optionalSummary().map(StringFilter::copy).orElse(null);
        this.changedFields = other.optionalChangedFields().map(StringFilter::copy).orElse(null);
        this.previousTitle = other.optionalPreviousTitle().map(StringFilter::copy).orElse(null);
        this.currentTitle = other.optionalCurrentTitle().map(StringFilter::copy).orElse(null);
        this.previousParentCode = other.optionalPreviousParentCode().map(StringFilter::copy).orElse(null);
        this.currentParentCode = other.optionalCurrentParentCode().map(StringFilter::copy).orElse(null);
        this.previousVersionNumber = other.optionalPreviousVersionNumber().map(IntegerFilter::copy).orElse(null);
        this.currentVersionNumber = other.optionalCurrentVersionNumber().map(IntegerFilter::copy).orElse(null);
        this.previousContentHash = other.optionalPreviousContentHash().map(StringFilter::copy).orElse(null);
        this.currentContentHash = other.optionalCurrentContentHash().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.documentId = other.optionalDocumentId().map(LongFilter::copy).orElse(null);
        this.documentVersionId = other.optionalDocumentVersionId().map(LongFilter::copy).orElse(null);
        this.changedById = other.optionalChangedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DocumentChangeCriteria copy() {
        return new DocumentChangeCriteria(this);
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

    public DocumentChangeTypeFilter getChangeType() {
        return changeType;
    }

    public Optional<DocumentChangeTypeFilter> optionalChangeType() {
        return Optional.ofNullable(changeType);
    }

    public DocumentChangeTypeFilter changeType() {
        if (changeType == null) {
            setChangeType(new DocumentChangeTypeFilter());
        }
        return changeType;
    }

    public void setChangeType(DocumentChangeTypeFilter changeType) {
        this.changeType = changeType;
    }

    public ZonedDateTimeFilter getChangedAt() {
        return changedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalChangedAt() {
        return Optional.ofNullable(changedAt);
    }

    public ZonedDateTimeFilter changedAt() {
        if (changedAt == null) {
            setChangedAt(new ZonedDateTimeFilter());
        }
        return changedAt;
    }

    public void setChangedAt(ZonedDateTimeFilter changedAt) {
        this.changedAt = changedAt;
    }

    public StringFilter getSummary() {
        return summary;
    }

    public Optional<StringFilter> optionalSummary() {
        return Optional.ofNullable(summary);
    }

    public StringFilter summary() {
        if (summary == null) {
            setSummary(new StringFilter());
        }
        return summary;
    }

    public void setSummary(StringFilter summary) {
        this.summary = summary;
    }

    public StringFilter getChangedFields() {
        return changedFields;
    }

    public Optional<StringFilter> optionalChangedFields() {
        return Optional.ofNullable(changedFields);
    }

    public StringFilter changedFields() {
        if (changedFields == null) {
            setChangedFields(new StringFilter());
        }
        return changedFields;
    }

    public void setChangedFields(StringFilter changedFields) {
        this.changedFields = changedFields;
    }

    public StringFilter getPreviousTitle() {
        return previousTitle;
    }

    public Optional<StringFilter> optionalPreviousTitle() {
        return Optional.ofNullable(previousTitle);
    }

    public StringFilter previousTitle() {
        if (previousTitle == null) {
            setPreviousTitle(new StringFilter());
        }
        return previousTitle;
    }

    public void setPreviousTitle(StringFilter previousTitle) {
        this.previousTitle = previousTitle;
    }

    public StringFilter getCurrentTitle() {
        return currentTitle;
    }

    public Optional<StringFilter> optionalCurrentTitle() {
        return Optional.ofNullable(currentTitle);
    }

    public StringFilter currentTitle() {
        if (currentTitle == null) {
            setCurrentTitle(new StringFilter());
        }
        return currentTitle;
    }

    public void setCurrentTitle(StringFilter currentTitle) {
        this.currentTitle = currentTitle;
    }

    public StringFilter getPreviousParentCode() {
        return previousParentCode;
    }

    public Optional<StringFilter> optionalPreviousParentCode() {
        return Optional.ofNullable(previousParentCode);
    }

    public StringFilter previousParentCode() {
        if (previousParentCode == null) {
            setPreviousParentCode(new StringFilter());
        }
        return previousParentCode;
    }

    public void setPreviousParentCode(StringFilter previousParentCode) {
        this.previousParentCode = previousParentCode;
    }

    public StringFilter getCurrentParentCode() {
        return currentParentCode;
    }

    public Optional<StringFilter> optionalCurrentParentCode() {
        return Optional.ofNullable(currentParentCode);
    }

    public StringFilter currentParentCode() {
        if (currentParentCode == null) {
            setCurrentParentCode(new StringFilter());
        }
        return currentParentCode;
    }

    public void setCurrentParentCode(StringFilter currentParentCode) {
        this.currentParentCode = currentParentCode;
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

    public IntegerFilter getCurrentVersionNumber() {
        return currentVersionNumber;
    }

    public Optional<IntegerFilter> optionalCurrentVersionNumber() {
        return Optional.ofNullable(currentVersionNumber);
    }

    public IntegerFilter currentVersionNumber() {
        if (currentVersionNumber == null) {
            setCurrentVersionNumber(new IntegerFilter());
        }
        return currentVersionNumber;
    }

    public void setCurrentVersionNumber(IntegerFilter currentVersionNumber) {
        this.currentVersionNumber = currentVersionNumber;
    }

    public StringFilter getPreviousContentHash() {
        return previousContentHash;
    }

    public Optional<StringFilter> optionalPreviousContentHash() {
        return Optional.ofNullable(previousContentHash);
    }

    public StringFilter previousContentHash() {
        if (previousContentHash == null) {
            setPreviousContentHash(new StringFilter());
        }
        return previousContentHash;
    }

    public void setPreviousContentHash(StringFilter previousContentHash) {
        this.previousContentHash = previousContentHash;
    }

    public StringFilter getCurrentContentHash() {
        return currentContentHash;
    }

    public Optional<StringFilter> optionalCurrentContentHash() {
        return Optional.ofNullable(currentContentHash);
    }

    public StringFilter currentContentHash() {
        if (currentContentHash == null) {
            setCurrentContentHash(new StringFilter());
        }
        return currentContentHash;
    }

    public void setCurrentContentHash(StringFilter currentContentHash) {
        this.currentContentHash = currentContentHash;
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

    public LongFilter getDocumentVersionId() {
        return documentVersionId;
    }

    public Optional<LongFilter> optionalDocumentVersionId() {
        return Optional.ofNullable(documentVersionId);
    }

    public LongFilter documentVersionId() {
        if (documentVersionId == null) {
            setDocumentVersionId(new LongFilter());
        }
        return documentVersionId;
    }

    public void setDocumentVersionId(LongFilter documentVersionId) {
        this.documentVersionId = documentVersionId;
    }

    public LongFilter getChangedById() {
        return changedById;
    }

    public Optional<LongFilter> optionalChangedById() {
        return Optional.ofNullable(changedById);
    }

    public LongFilter changedById() {
        if (changedById == null) {
            setChangedById(new LongFilter());
        }
        return changedById;
    }

    public void setChangedById(LongFilter changedById) {
        this.changedById = changedById;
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
        final DocumentChangeCriteria that = (DocumentChangeCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(changeType, that.changeType) &&
            Objects.equals(changedAt, that.changedAt) &&
            Objects.equals(summary, that.summary) &&
            Objects.equals(changedFields, that.changedFields) &&
            Objects.equals(previousTitle, that.previousTitle) &&
            Objects.equals(currentTitle, that.currentTitle) &&
            Objects.equals(previousParentCode, that.previousParentCode) &&
            Objects.equals(currentParentCode, that.currentParentCode) &&
            Objects.equals(previousVersionNumber, that.previousVersionNumber) &&
            Objects.equals(currentVersionNumber, that.currentVersionNumber) &&
            Objects.equals(previousContentHash, that.previousContentHash) &&
            Objects.equals(currentContentHash, that.currentContentHash) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(documentId, that.documentId) &&
            Objects.equals(documentVersionId, that.documentVersionId) &&
            Objects.equals(changedById, that.changedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            changeType,
            changedAt,
            summary,
            changedFields,
            previousTitle,
            currentTitle,
            previousParentCode,
            currentParentCode,
            previousVersionNumber,
            currentVersionNumber,
            previousContentHash,
            currentContentHash,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            documentId,
            documentVersionId,
            changedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentChangeCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalChangeType().map(f -> "changeType=" + f + ", ").orElse("") +
            optionalChangedAt().map(f -> "changedAt=" + f + ", ").orElse("") +
            optionalSummary().map(f -> "summary=" + f + ", ").orElse("") +
            optionalChangedFields().map(f -> "changedFields=" + f + ", ").orElse("") +
            optionalPreviousTitle().map(f -> "previousTitle=" + f + ", ").orElse("") +
            optionalCurrentTitle().map(f -> "currentTitle=" + f + ", ").orElse("") +
            optionalPreviousParentCode().map(f -> "previousParentCode=" + f + ", ").orElse("") +
            optionalCurrentParentCode().map(f -> "currentParentCode=" + f + ", ").orElse("") +
            optionalPreviousVersionNumber().map(f -> "previousVersionNumber=" + f + ", ").orElse("") +
            optionalCurrentVersionNumber().map(f -> "currentVersionNumber=" + f + ", ").orElse("") +
            optionalPreviousContentHash().map(f -> "previousContentHash=" + f + ", ").orElse("") +
            optionalCurrentContentHash().map(f -> "currentContentHash=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDocumentId().map(f -> "documentId=" + f + ", ").orElse("") +
            optionalDocumentVersionId().map(f -> "documentVersionId=" + f + ", ").orElse("") +
            optionalChangedById().map(f -> "changedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

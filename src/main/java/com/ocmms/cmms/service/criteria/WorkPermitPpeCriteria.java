package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.WorkPermitPpe} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.WorkPermitPpeResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /work-permit-ppes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitPpeCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter quantityRequired;

    private BooleanFilter verified;

    private StringFilter verificationNote;

    private ZonedDateTimeFilter verifiedAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter workPermitId;

    private LongFilter ppeTypeId;

    private LongFilter verifiedById;

    private Boolean distinct;

    public WorkPermitPpeCriteria() {}

    public WorkPermitPpeCriteria(WorkPermitPpeCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.quantityRequired = other.optionalQuantityRequired().map(IntegerFilter::copy).orElse(null);
        this.verified = other.optionalVerified().map(BooleanFilter::copy).orElse(null);
        this.verificationNote = other.optionalVerificationNote().map(StringFilter::copy).orElse(null);
        this.verifiedAt = other.optionalVerifiedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.workPermitId = other.optionalWorkPermitId().map(LongFilter::copy).orElse(null);
        this.ppeTypeId = other.optionalPpeTypeId().map(LongFilter::copy).orElse(null);
        this.verifiedById = other.optionalVerifiedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WorkPermitPpeCriteria copy() {
        return new WorkPermitPpeCriteria(this);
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

    public IntegerFilter getQuantityRequired() {
        return quantityRequired;
    }

    public Optional<IntegerFilter> optionalQuantityRequired() {
        return Optional.ofNullable(quantityRequired);
    }

    public IntegerFilter quantityRequired() {
        if (quantityRequired == null) {
            setQuantityRequired(new IntegerFilter());
        }
        return quantityRequired;
    }

    public void setQuantityRequired(IntegerFilter quantityRequired) {
        this.quantityRequired = quantityRequired;
    }

    public BooleanFilter getVerified() {
        return verified;
    }

    public Optional<BooleanFilter> optionalVerified() {
        return Optional.ofNullable(verified);
    }

    public BooleanFilter verified() {
        if (verified == null) {
            setVerified(new BooleanFilter());
        }
        return verified;
    }

    public void setVerified(BooleanFilter verified) {
        this.verified = verified;
    }

    public StringFilter getVerificationNote() {
        return verificationNote;
    }

    public Optional<StringFilter> optionalVerificationNote() {
        return Optional.ofNullable(verificationNote);
    }

    public StringFilter verificationNote() {
        if (verificationNote == null) {
            setVerificationNote(new StringFilter());
        }
        return verificationNote;
    }

    public void setVerificationNote(StringFilter verificationNote) {
        this.verificationNote = verificationNote;
    }

    public ZonedDateTimeFilter getVerifiedAt() {
        return verifiedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalVerifiedAt() {
        return Optional.ofNullable(verifiedAt);
    }

    public ZonedDateTimeFilter verifiedAt() {
        if (verifiedAt == null) {
            setVerifiedAt(new ZonedDateTimeFilter());
        }
        return verifiedAt;
    }

    public void setVerifiedAt(ZonedDateTimeFilter verifiedAt) {
        this.verifiedAt = verifiedAt;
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

    public LongFilter getWorkPermitId() {
        return workPermitId;
    }

    public Optional<LongFilter> optionalWorkPermitId() {
        return Optional.ofNullable(workPermitId);
    }

    public LongFilter workPermitId() {
        if (workPermitId == null) {
            setWorkPermitId(new LongFilter());
        }
        return workPermitId;
    }

    public void setWorkPermitId(LongFilter workPermitId) {
        this.workPermitId = workPermitId;
    }

    public LongFilter getPpeTypeId() {
        return ppeTypeId;
    }

    public Optional<LongFilter> optionalPpeTypeId() {
        return Optional.ofNullable(ppeTypeId);
    }

    public LongFilter ppeTypeId() {
        if (ppeTypeId == null) {
            setPpeTypeId(new LongFilter());
        }
        return ppeTypeId;
    }

    public void setPpeTypeId(LongFilter ppeTypeId) {
        this.ppeTypeId = ppeTypeId;
    }

    public LongFilter getVerifiedById() {
        return verifiedById;
    }

    public Optional<LongFilter> optionalVerifiedById() {
        return Optional.ofNullable(verifiedById);
    }

    public LongFilter verifiedById() {
        if (verifiedById == null) {
            setVerifiedById(new LongFilter());
        }
        return verifiedById;
    }

    public void setVerifiedById(LongFilter verifiedById) {
        this.verifiedById = verifiedById;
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
        final WorkPermitPpeCriteria that = (WorkPermitPpeCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(quantityRequired, that.quantityRequired) &&
            Objects.equals(verified, that.verified) &&
            Objects.equals(verificationNote, that.verificationNote) &&
            Objects.equals(verifiedAt, that.verifiedAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(workPermitId, that.workPermitId) &&
            Objects.equals(ppeTypeId, that.ppeTypeId) &&
            Objects.equals(verifiedById, that.verifiedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            quantityRequired,
            verified,
            verificationNote,
            verifiedAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            workPermitId,
            ppeTypeId,
            verifiedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitPpeCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalQuantityRequired().map(f -> "quantityRequired=" + f + ", ").orElse("") +
            optionalVerified().map(f -> "verified=" + f + ", ").orElse("") +
            optionalVerificationNote().map(f -> "verificationNote=" + f + ", ").orElse("") +
            optionalVerifiedAt().map(f -> "verifiedAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalWorkPermitId().map(f -> "workPermitId=" + f + ", ").orElse("") +
            optionalPpeTypeId().map(f -> "ppeTypeId=" + f + ", ").orElse("") +
            optionalVerifiedById().map(f -> "verifiedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

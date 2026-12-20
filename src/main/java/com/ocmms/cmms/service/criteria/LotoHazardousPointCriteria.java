package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.LotoStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.LotoHazardousPoint} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.LotoHazardousPointResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /loto-hazardous-points?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoHazardousPointCriteria implements Serializable, Criteria {

    /**
     * Class for filtering LotoStatus
     */
    public static class LotoStatusFilter extends Filter<LotoStatus> {

        public LotoStatusFilter() {}

        public LotoStatusFilter(LotoStatusFilter filter) {
            super(filter);
        }

        @Override
        public LotoStatusFilter copy() {
            return new LotoStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter location;

    private StringFilter method;

    private StringFilter note;

    private StringFilter pointTag;

    private StringFilter verification;

    private StringFilter energyDimension;

    private StringFilter energyRelease;

    private LotoStatusFilter status;

    private LongFilter version;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter lotoPotentialHazardousId;

    private LongFilter developedById;

    private LongFilter reviewedById;

    private LongFilter releasedById;

    private LongFilter lotoLabelInformationId;

    private Boolean distinct;

    public LotoHazardousPointCriteria() {}

    public LotoHazardousPointCriteria(LotoHazardousPointCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.location = other.optionalLocation().map(StringFilter::copy).orElse(null);
        this.method = other.optionalMethod().map(StringFilter::copy).orElse(null);
        this.note = other.optionalNote().map(StringFilter::copy).orElse(null);
        this.pointTag = other.optionalPointTag().map(StringFilter::copy).orElse(null);
        this.verification = other.optionalVerification().map(StringFilter::copy).orElse(null);
        this.energyDimension = other.optionalEnergyDimension().map(StringFilter::copy).orElse(null);
        this.energyRelease = other.optionalEnergyRelease().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(LotoStatusFilter::copy).orElse(null);
        this.version = other.optionalVersion().map(LongFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.lotoPotentialHazardousId = other.optionalLotoPotentialHazardousId().map(LongFilter::copy).orElse(null);
        this.developedById = other.optionalDevelopedById().map(LongFilter::copy).orElse(null);
        this.reviewedById = other.optionalReviewedById().map(LongFilter::copy).orElse(null);
        this.releasedById = other.optionalReleasedById().map(LongFilter::copy).orElse(null);
        this.lotoLabelInformationId = other.optionalLotoLabelInformationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public LotoHazardousPointCriteria copy() {
        return new LotoHazardousPointCriteria(this);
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

    public StringFilter getLocation() {
        return location;
    }

    public Optional<StringFilter> optionalLocation() {
        return Optional.ofNullable(location);
    }

    public StringFilter location() {
        if (location == null) {
            setLocation(new StringFilter());
        }
        return location;
    }

    public void setLocation(StringFilter location) {
        this.location = location;
    }

    public StringFilter getMethod() {
        return method;
    }

    public Optional<StringFilter> optionalMethod() {
        return Optional.ofNullable(method);
    }

    public StringFilter method() {
        if (method == null) {
            setMethod(new StringFilter());
        }
        return method;
    }

    public void setMethod(StringFilter method) {
        this.method = method;
    }

    public StringFilter getNote() {
        return note;
    }

    public Optional<StringFilter> optionalNote() {
        return Optional.ofNullable(note);
    }

    public StringFilter note() {
        if (note == null) {
            setNote(new StringFilter());
        }
        return note;
    }

    public void setNote(StringFilter note) {
        this.note = note;
    }

    public StringFilter getPointTag() {
        return pointTag;
    }

    public Optional<StringFilter> optionalPointTag() {
        return Optional.ofNullable(pointTag);
    }

    public StringFilter pointTag() {
        if (pointTag == null) {
            setPointTag(new StringFilter());
        }
        return pointTag;
    }

    public void setPointTag(StringFilter pointTag) {
        this.pointTag = pointTag;
    }

    public StringFilter getVerification() {
        return verification;
    }

    public Optional<StringFilter> optionalVerification() {
        return Optional.ofNullable(verification);
    }

    public StringFilter verification() {
        if (verification == null) {
            setVerification(new StringFilter());
        }
        return verification;
    }

    public void setVerification(StringFilter verification) {
        this.verification = verification;
    }

    public StringFilter getEnergyDimension() {
        return energyDimension;
    }

    public Optional<StringFilter> optionalEnergyDimension() {
        return Optional.ofNullable(energyDimension);
    }

    public StringFilter energyDimension() {
        if (energyDimension == null) {
            setEnergyDimension(new StringFilter());
        }
        return energyDimension;
    }

    public void setEnergyDimension(StringFilter energyDimension) {
        this.energyDimension = energyDimension;
    }

    public StringFilter getEnergyRelease() {
        return energyRelease;
    }

    public Optional<StringFilter> optionalEnergyRelease() {
        return Optional.ofNullable(energyRelease);
    }

    public StringFilter energyRelease() {
        if (energyRelease == null) {
            setEnergyRelease(new StringFilter());
        }
        return energyRelease;
    }

    public void setEnergyRelease(StringFilter energyRelease) {
        this.energyRelease = energyRelease;
    }

    public LotoStatusFilter getStatus() {
        return status;
    }

    public Optional<LotoStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public LotoStatusFilter status() {
        if (status == null) {
            setStatus(new LotoStatusFilter());
        }
        return status;
    }

    public void setStatus(LotoStatusFilter status) {
        this.status = status;
    }

    public LongFilter getVersion() {
        return version;
    }

    public Optional<LongFilter> optionalVersion() {
        return Optional.ofNullable(version);
    }

    public LongFilter version() {
        if (version == null) {
            setVersion(new LongFilter());
        }
        return version;
    }

    public void setVersion(LongFilter version) {
        this.version = version;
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

    public LongFilter getLotoPotentialHazardousId() {
        return lotoPotentialHazardousId;
    }

    public Optional<LongFilter> optionalLotoPotentialHazardousId() {
        return Optional.ofNullable(lotoPotentialHazardousId);
    }

    public LongFilter lotoPotentialHazardousId() {
        if (lotoPotentialHazardousId == null) {
            setLotoPotentialHazardousId(new LongFilter());
        }
        return lotoPotentialHazardousId;
    }

    public void setLotoPotentialHazardousId(LongFilter lotoPotentialHazardousId) {
        this.lotoPotentialHazardousId = lotoPotentialHazardousId;
    }

    public LongFilter getDevelopedById() {
        return developedById;
    }

    public Optional<LongFilter> optionalDevelopedById() {
        return Optional.ofNullable(developedById);
    }

    public LongFilter developedById() {
        if (developedById == null) {
            setDevelopedById(new LongFilter());
        }
        return developedById;
    }

    public void setDevelopedById(LongFilter developedById) {
        this.developedById = developedById;
    }

    public LongFilter getReviewedById() {
        return reviewedById;
    }

    public Optional<LongFilter> optionalReviewedById() {
        return Optional.ofNullable(reviewedById);
    }

    public LongFilter reviewedById() {
        if (reviewedById == null) {
            setReviewedById(new LongFilter());
        }
        return reviewedById;
    }

    public void setReviewedById(LongFilter reviewedById) {
        this.reviewedById = reviewedById;
    }

    public LongFilter getReleasedById() {
        return releasedById;
    }

    public Optional<LongFilter> optionalReleasedById() {
        return Optional.ofNullable(releasedById);
    }

    public LongFilter releasedById() {
        if (releasedById == null) {
            setReleasedById(new LongFilter());
        }
        return releasedById;
    }

    public void setReleasedById(LongFilter releasedById) {
        this.releasedById = releasedById;
    }

    public LongFilter getLotoLabelInformationId() {
        return lotoLabelInformationId;
    }

    public Optional<LongFilter> optionalLotoLabelInformationId() {
        return Optional.ofNullable(lotoLabelInformationId);
    }

    public LongFilter lotoLabelInformationId() {
        if (lotoLabelInformationId == null) {
            setLotoLabelInformationId(new LongFilter());
        }
        return lotoLabelInformationId;
    }

    public void setLotoLabelInformationId(LongFilter lotoLabelInformationId) {
        this.lotoLabelInformationId = lotoLabelInformationId;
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
        final LotoHazardousPointCriteria that = (LotoHazardousPointCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(location, that.location) &&
            Objects.equals(method, that.method) &&
            Objects.equals(note, that.note) &&
            Objects.equals(pointTag, that.pointTag) &&
            Objects.equals(verification, that.verification) &&
            Objects.equals(energyDimension, that.energyDimension) &&
            Objects.equals(energyRelease, that.energyRelease) &&
            Objects.equals(status, that.status) &&
            Objects.equals(version, that.version) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(lotoPotentialHazardousId, that.lotoPotentialHazardousId) &&
            Objects.equals(developedById, that.developedById) &&
            Objects.equals(reviewedById, that.reviewedById) &&
            Objects.equals(releasedById, that.releasedById) &&
            Objects.equals(lotoLabelInformationId, that.lotoLabelInformationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            location,
            method,
            note,
            pointTag,
            verification,
            energyDimension,
            energyRelease,
            status,
            version,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            lotoPotentialHazardousId,
            developedById,
            reviewedById,
            releasedById,
            lotoLabelInformationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoHazardousPointCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalLocation().map(f -> "location=" + f + ", ").orElse("") +
            optionalMethod().map(f -> "method=" + f + ", ").orElse("") +
            optionalNote().map(f -> "note=" + f + ", ").orElse("") +
            optionalPointTag().map(f -> "pointTag=" + f + ", ").orElse("") +
            optionalVerification().map(f -> "verification=" + f + ", ").orElse("") +
            optionalEnergyDimension().map(f -> "energyDimension=" + f + ", ").orElse("") +
            optionalEnergyRelease().map(f -> "energyRelease=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalVersion().map(f -> "version=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalLotoPotentialHazardousId().map(f -> "lotoPotentialHazardousId=" + f + ", ").orElse("") +
            optionalDevelopedById().map(f -> "developedById=" + f + ", ").orElse("") +
            optionalReviewedById().map(f -> "reviewedById=" + f + ", ").orElse("") +
            optionalReleasedById().map(f -> "releasedById=" + f + ", ").orElse("") +
            optionalLotoLabelInformationId().map(f -> "lotoLabelInformationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
